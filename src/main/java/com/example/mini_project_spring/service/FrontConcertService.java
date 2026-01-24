package com.example.mini_project_spring.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.mini_project_spring.domain.Artist;
import com.example.mini_project_spring.domain.Concert;
import com.example.mini_project_spring.dto.front.FrontConcertDto;
import com.example.mini_project_spring.repository.ArtistRepository;
import com.example.mini_project_spring.repository.ConcertRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FrontConcertService {
	
	private final ArtistRepository artistRepository;
	private final ConcertRepository concertRepository;
	
	@Transactional(readOnly = true)
	public List<FrontConcertDto> getFrontConcerts() {

	  List<Artist> artists = artistRepository.findAllByOrderByDebutDateAsc();
	  List<Concert> concerts = concertRepository.findAllWithArtistOrUnitOrderByConcertDateAsc();

	  // ✅ 콘서트를 "표시용 그룹명"으로 묶기 (아티스트 or 유닛의 부모아티스트)
	  Map<String, List<Concert>> map = concerts.stream()
			    .collect(Collectors.groupingBy(c -> {
			      if (c.getArtist() != null) return c.getArtist().getGroupName();

			      // ✅ 유닛이면 unit.artist 가 부모 그룹
			      if (c.getUnit() != null && c.getUnit().getArtist() != null)
			        return c.getUnit().getArtist().getGroupName();

			      return "UNKNOWN";
	}));

	  return artists.stream()
	      .map(a -> new FrontConcertDto(a, map.getOrDefault(a.getGroupName(), List.of())))
	      .toList();
	}

	@Transactional(readOnly = true)
	public FrontConcertDto getFrontConcert(String groupName) {

	  Artist a = artistRepository.findByGroupName(groupName)
	      .orElseThrow(() -> new IllegalArgumentException("group not found: " + groupName));

	  List<Concert> concerts = concertRepository.findByGroupNameIncludeUnit(groupName);

	  return new FrontConcertDto(a, concerts);
	}

}
