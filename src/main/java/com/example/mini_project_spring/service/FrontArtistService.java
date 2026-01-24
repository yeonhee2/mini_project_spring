package com.example.mini_project_spring.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.mini_project_spring.domain.Artist;
import com.example.mini_project_spring.domain.Image;
import com.example.mini_project_spring.domain.Member;
import com.example.mini_project_spring.dto.front.FrontArtistDto;
import com.example.mini_project_spring.repository.ArtistRepository;
import com.example.mini_project_spring.repository.ImageRepository;
import com.example.mini_project_spring.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FrontArtistService {

	private final ArtistRepository artistRepository;
	private final MemberRepository memberRepository;
	private final ImageRepository imageRepository;
	
	public List<FrontArtistDto> getFrontArtists() {

	    List<Artist> artists = artistRepository.findAllByOrderByDebutDateAsc();
	    if (artists.isEmpty()) return List.of();

	    // =========================
	    // 1) artistIds
	    // =========================
	    List<Long> artistIds = artists.stream()
	        .map(Artist::getArtistId)
	        .toList();

	    // =========================
	    // 2) 멤버들 조회 + memberMap (artistId -> members)
	    // =========================
	    List<Member> allMembers =
	        memberRepository.findByArtist_ArtistIdInOrderByMemberPkAsc(artistIds);

	    Map<Long, List<Member>> memberMap = allMembers.stream()
	        .collect(Collectors.groupingBy(m -> m.getArtist().getArtistId()));

	    // =========================
	    // 3) 그룹 이미지 맵 (artistId -> url)
	    // =========================
	    Map<Long, String> groupLogoMap = imageRepository
	        .findByTargetTypeAndImageType("GROUP", "LOGO")
	        .stream()
	        .collect(Collectors.toMap(
	            Image::getTargetId,
	            Image::getPublicUrl,
	            (a, b) -> a // 중복이면 첫번째
	        ));

	    Map<Long, String> groupCoverMap = imageRepository
	        .findByTargetTypeAndImageType("GROUP", "COVER")
	        .stream()
	        .collect(Collectors.toMap(Image::getTargetId, Image::getPublicUrl, (a, b) -> a));

	    Map<Long, String> groupProfileMap = imageRepository
	        .findByTargetTypeAndImageType("GROUP", "PROFILE")
	        .stream()
	        .collect(Collectors.toMap(Image::getTargetId, Image::getPublicUrl, (a, b) -> a));

	    // =========================
	    // 4) 멤버 프로필 이미지 맵 (member_pk -> url)
	    //    ※ target_id = member_pk 라고 했으니 이게 정답
	    // =========================
	    List<Long> memberPks = allMembers.stream()
	        .map(Member::getMemberPk)
	        .toList();

	    Map<Long, String> memberProfileMap = imageRepository
	        .findByTargetTypeAndImageTypeAndTargetIdIn("MEMBER", "PROFILE", memberPks)
	        .stream()
	        .collect(Collectors.toMap(Image::getTargetId, Image::getPublicUrl, (a, b) -> a));

	    // =========================
	    // 5) DTO 만들기
	    //    - 그룹 로고/커버/프로필 url 주입
	    //    - 멤버 프로필 url은 멤버 DTO에 주입(FrontMemberDto 필요)
	    // =========================
	    return artists.stream()
	        .map(a -> {
	          List<Member> members = memberMap.getOrDefault(a.getArtistId(), List.of());
	          return FrontArtistDto.from(a, members,
	              groupLogoMap.get(a.getArtistId()),
	              groupCoverMap.get(a.getArtistId()),
	              groupProfileMap.get(a.getArtistId()),
	              memberProfileMap
	          );
	        })
	        .toList();
	  }
	
	public FrontArtistDto getFrontArtist(String group) {

	    Artist artist = artistRepository.findByGroupName(group)
	        .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 그룹입니다."));

	    List<Member> members =
	        memberRepository.findByArtist_ArtistIdOrderByMemberPkAsc(artist.getArtistId());

	    // 그룹 이미지
	    String logoUrl = imageRepository.findByTargetTypeAndImageType("GROUP", "LOGO")
	        .stream().filter(i -> i.getTargetId().equals(artist.getArtistId()))
	        .map(Image::getPublicUrl).findFirst().orElse(null);

	    String coverUrl = imageRepository.findByTargetTypeAndImageType("GROUP", "COVER")
	        .stream().filter(i -> i.getTargetId().equals(artist.getArtistId()))
	        .map(Image::getPublicUrl).findFirst().orElse(null);

	    String profileUrl = imageRepository.findByTargetTypeAndImageType("GROUP", "PROFILE")
	        .stream().filter(i -> i.getTargetId().equals(artist.getArtistId()))
	        .map(Image::getPublicUrl).findFirst().orElse(null);

	    // 멤버 프로필 이미지 맵
	    List<Long> memberPks = members.stream().map(Member::getMemberPk).toList();
	    Map<Long, String> memberProfileMap = imageRepository
	        .findByTargetTypeAndImageTypeAndTargetIdIn("MEMBER", "PROFILE", memberPks)
	        .stream()
	        .collect(Collectors.toMap(Image::getTargetId, Image::getPublicUrl, (a, b) -> a));

	    return FrontArtistDto.from(artist, members, logoUrl, coverUrl, profileUrl, memberProfileMap);
	  }
}
