package com.example.mini_project_spring.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mini_project_spring.common.ApiResponse;
import com.example.mini_project_spring.dto.front.FrontConcertDto;
import com.example.mini_project_spring.service.FrontConcertService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/front/concerts")
public class FrontConcertController {
	
	private final FrontConcertService frontConcertService;
	
	@GetMapping
	public ApiResponse<List<FrontConcertDto>> getConcerts() {
		return ApiResponse.success(frontConcertService.getFrontConcerts());
	}
	
	@GetMapping("/{group}")
	public ApiResponse<FrontConcertDto> getConcert(@PathVariable String group) {
		return ApiResponse.success(frontConcertService.getFrontConcert(group));
	}
	
}
