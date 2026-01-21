package com.example.mini_project_spring.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.mini_project_spring.domain.Artist;
import com.example.mini_project_spring.domain.Member;
import com.example.mini_project_spring.dto.front.FrontArtistDto;
import com.example.mini_project_spring.repository.ArtistRepository;
import com.example.mini_project_spring.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FrontArtistService {

	private final ArtistRepository artistRepository;
	private final MemberRepository memberRepository;
	
	public List<FrontArtistDto> getFrontArtists() {
		
		List<Artist> artists = artistRepository.findAllByOrderByDebutDateAsc();
		
		if (artists.isEmpty()) return List.of();
		
		List<Long> artistIds = artists.stream()
							.map(Artist::getArtistId)
							.toList();
		
		Map<Long, List<Member>> memberMap = 
				memberRepository.findByArtist_ArtistIdInOrderByMemberIdAsc(artistIds).stream()
					.collect(Collectors.groupingBy(m -> m.getArtist().getArtistId()));
		
		return artists.stream()
				.map(a -> new FrontArtistDto(
						a,
						memberMap.getOrDefault(a.getArtistId(), List.of())
				))
				.toList();
	}
	
	public FrontArtistDto getFrontArtist(String group) {
		
		Artist artist = artistRepository.findByGroupName(group)
				.orElseThrow(() -> new IllegalArgumentException("존재하지 않는 그룹입니다."));
		
		List<Member> members = 
				memberRepository.findByArtist_ArtistIdOrderByMemberIdAsc(artist.getArtistId());
		
		return new FrontArtistDto(artist, members);
	}
}
