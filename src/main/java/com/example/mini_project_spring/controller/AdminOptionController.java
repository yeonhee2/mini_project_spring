package com.example.mini_project_spring.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.mini_project_spring.common.ApiResponse;
import com.example.mini_project_spring.dto.ArtistOptionDto;
import com.example.mini_project_spring.dto.MemberOptionDto;
import com.example.mini_project_spring.dto.UnitOptionDto;
import com.example.mini_project_spring.repository.ArtistRepository;
import com.example.mini_project_spring.repository.MemberRepository;
import com.example.mini_project_spring.repository.UnitRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/options")
public class AdminOptionController {
	
	  private final ArtistRepository artistRepository;
	  private final MemberRepository memberRepository;
	  private final UnitRepository unitRepository;

	  @GetMapping("/artists")
	  public ResponseEntity<ApiResponse<List<ArtistOptionDto>>> artists() {
	    var data = artistRepository.findAllByOrderByDebutDateAsc().stream()
	      .map(a -> new ArtistOptionDto(a.getArtistId(), a.getGroupName()))
	      .toList();
	    return ResponseEntity.ok(ApiResponse.success(data));
	  }

	  @GetMapping("/members")
	  public ResponseEntity<ApiResponse<List<MemberOptionDto>>> members(
	      @RequestParam(name = "artistId", required = false) Long artistId
	  ) {
	    var list = (artistId == null)
	      ? memberRepository.findAllByOrderByMemberPkAsc()
	      : memberRepository.findByArtist_ArtistIdOrderByMemberPkAsc(artistId);

	    var data = list.stream()
	      .map(m -> new MemberOptionDto(
	          m.getMemberPk(),
	          m.getArtist().getArtistId(),
	          m.getName()
	      ))
	      .toList();

	    return ResponseEntity.ok(ApiResponse.success(data));
	  }

	  @GetMapping("/units")
	  public ResponseEntity<ApiResponse<List<UnitOptionDto>>> units(
	      @RequestParam(name="artistId", required=false) Long artistId
	  ) {
	    var list = (artistId == null)
	      ? unitRepository.findAllByOrderByUnitIdAsc()
	      : unitRepository.findByArtist_ArtistIdOrderByUnitIdAsc(artistId);

	    var data = list.stream()
	      .map(u -> new UnitOptionDto(u.getUnitId(), u.getArtist().getArtistId(), u.getUnitName()))
	      .toList();

	    return ResponseEntity.ok(ApiResponse.success(data));
	  }
}
