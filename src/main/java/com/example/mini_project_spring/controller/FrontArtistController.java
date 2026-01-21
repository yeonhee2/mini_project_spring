package com.example.mini_project_spring.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mini_project_spring.common.ApiResponse;
import com.example.mini_project_spring.dto.front.FrontArtistDto;
import com.example.mini_project_spring.service.FrontArtistService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/front/artists")
public class FrontArtistController {
	
	private final FrontArtistService frontArtistService;
	
	@GetMapping
	public ApiResponse<List<FrontArtistDto>> getArtists() {
		return ApiResponse.success(frontArtistService.getFrontArtists());
	}
	
	@GetMapping("/{group}")
	public ApiResponse<FrontArtistDto> getArtist(@PathVariable String group) {
		return ApiResponse.success(frontArtistService.getFrontArtist(group));
	}
}
