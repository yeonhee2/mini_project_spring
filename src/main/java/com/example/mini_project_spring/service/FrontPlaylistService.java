package com.example.mini_project_spring.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.mini_project_spring.domain.Artist;
import com.example.mini_project_spring.domain.Member;
import com.example.mini_project_spring.domain.Playlist;
import com.example.mini_project_spring.dto.front.FrontPlaylistDto;
import com.example.mini_project_spring.repository.ArtistRepository;
import com.example.mini_project_spring.repository.MemberRepository;
import com.example.mini_project_spring.repository.PlaylistRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FrontPlaylistService {
	
	private final ArtistRepository artistRepository;
	private final MemberRepository memberRepository;
	private final PlaylistRepository playlistRepository;
	
	// 전체 목록
    public List<FrontPlaylistDto> getFrontPlaylists() {

        List<Artist> artists = artistRepository.findAllByOrderByDebutDateAsc();
        if (artists.isEmpty()) return List.of();

        List<Long> artistIds = artists.stream()
                .map(Artist::getArtistId)
                .toList();

        // 1) 멤버 전체 조회
        List<Member> allMembers = memberRepository
                .findByArtist_ArtistIdInOrderByMemberPkAsc(artistIds);

        // 2) artistId -> members
        Map<Long, List<Member>> membersByArtistId = allMembers.stream()
                .collect(Collectors.groupingBy(m -> m.getArtist().getArtistId()));

        // 3) memberPk 리스트
        List<Long> memberPks = allMembers.stream()
                .map(Member::getMemberPk)
                .toList();

        // 4) memberPk -> playlists
        Map<Long, List<Playlist>> playlistByMemberPk =
                memberPks.isEmpty()
                        ? Map.of()
                        : playlistRepository.findByMember_MemberPkInOrderByPlaylistIdAsc(memberPks).stream()
                            .collect(Collectors.groupingBy(p -> p.getMember().getMemberPk()));

        // 5) DTO 조립
        return artists.stream()
                .map(a -> new FrontPlaylistDto(
                        a,
                        membersByArtistId.getOrDefault(a.getArtistId(), List.of()),
                        playlistByMemberPk
                ))
                .toList();
    }

    // 단건(group별)
    public FrontPlaylistDto getFrontPlaylist(String group) {

        Artist artist = artistRepository.findByGroupName(group)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 그룹입니다."));

        List<Member> members = memberRepository
                .findByArtist_ArtistIdOrderByMemberPkAsc(artist.getArtistId());

        List<Long> memberPks = members.stream()
                .map(Member::getMemberPk)
                .toList();

        Map<Long, List<Playlist>> playlistByMemberPk =
                memberPks.isEmpty()
                        ? Map.of()
                        : playlistRepository.findByMember_MemberPkInOrderByPlaylistIdAsc(memberPks).stream()
                            .collect(Collectors.groupingBy(p -> p.getMember().getMemberPk()));

        return new FrontPlaylistDto(artist, members, playlistByMemberPk);
    }

}
