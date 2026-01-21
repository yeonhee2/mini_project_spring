package com.example.mini_project_spring.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.mini_project_spring.domain.Artist;
import com.example.mini_project_spring.domain.Concert;
import com.example.mini_project_spring.dto.front.FrontConcertDto;
import com.example.mini_project_spring.repository.ArtistRepository;
import com.example.mini_project_spring.repository.ConcertRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FrontConcertService {
	
	private final ArtistRepository artistRepository;
	private final ConcertRepository concertRepository;
	
	// 전체 목록용
	public List<FrontConcertDto> getFrontConcerts() {
		List<Artist> artists = artistRepository.findAllByOrderByDebutDateAsc();
		if (artists.isEmpty()) return List.of();
		
		List<Long> artistIds = artists.stream().map(Artist::getArtistId).toList();
		
		Map<Long, List<Concert>> concertMap = 
			concertRepository.findByArtist_ArtistIdInOrderByConcertDateAsc(artistIds).stream()
				.collect(Collectors.groupingBy(c -> c.getArtist().getArtistId()));
		
		return artists.stream()
				.map(a -> new FrontConcertDto(
						a,
						concertMap.getOrDefault(a.getArtistId(), List.of())
				))
				.toList();
	}
	
	// 단건(group별) 조회용 
	public FrontConcertDto getFrontConcert(String group) {
		Artist artist = artistRepository.findByGroupName(group)
				.orElseThrow(() -> new IllegalArgumentException("존재하지 않는 그룹입니다."));
		
		List<Concert> concerts = 
				concertRepository.findByArtist_ArtistIdOrderByConcertDateAsc(artist.getArtistId());
		
		return new FrontConcertDto(artist, concerts);
	}

}
