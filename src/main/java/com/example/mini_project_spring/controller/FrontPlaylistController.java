package com.example.mini_project_spring.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mini_project_spring.common.ApiResponse;
import com.example.mini_project_spring.dto.front.FrontPlaylistDto;
import com.example.mini_project_spring.service.FrontPlaylistService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/front/playlists")
public class FrontPlaylistController {
	
	private final FrontPlaylistService frontPlaylistService;
	
	@GetMapping
	public ApiResponse<List<FrontPlaylistDto>> getPlaylists() {
        return ApiResponse.success(frontPlaylistService.getFrontPlaylists());
    }
	
	@GetMapping("/{group}")
    public ApiResponse<FrontPlaylistDto> getPlaylist(@PathVariable String group) {
        return ApiResponse.success(frontPlaylistService.getFrontPlaylist(group));
    }

}
