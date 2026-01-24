package com.example.mini_project_spring.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mini_project_spring.common.ApiResponse;
import com.example.mini_project_spring.dto.front.FrontAlbumDetailDto;
import com.example.mini_project_spring.dto.front.FrontAlbumDto;
import com.example.mini_project_spring.service.FrontAlbumService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/front/albums")
public class FrontAlbumController {
	
	private final FrontAlbumService frontAlbumService;

    // 전체 앨범 목록 (그룹별 묶음)
    // GET /api/front/albums
    @GetMapping
    public ApiResponse<List<FrontAlbumDto>> getAlbums() {
        return ApiResponse.success(frontAlbumService.getFrontAlbums());
    }

    // 그룹 1개 앨범 목록
    // GET /api/front/albums/{group}
    @GetMapping("/{group}")
    public ApiResponse<FrontAlbumDto> getAlbum(@PathVariable("group")
    		String group) {
        return ApiResponse.success(frontAlbumService.getFrontAlbum(group));
    }

    // 그룹 최신 앨범 상세 + 활동내역(AlbumPage 용)
    // GET /api/front/albums/{group}/detail
    @GetMapping("/{group}/detail")
    public ApiResponse<FrontAlbumDetailDto> getLatestAlbumDetail(@PathVariable("group") String group) {
        return ApiResponse.success(frontAlbumService.getLatestAlbumDetail(group));
    }

    // 특정 앨범 상세 + 활동내역(선택)
    // GET /api/front/albums/{group}/detail/{albumId}
    @GetMapping("/{group}/detail/{albumId}")
    public ApiResponse<FrontAlbumDetailDto> getAlbumDetail(
    		@PathVariable("group") String group,
    		@PathVariable("albumId") Long albumId
    ) {
        return ApiResponse.success(frontAlbumService.getAlbumDetailByAlbumId(group, albumId));
    }
}
