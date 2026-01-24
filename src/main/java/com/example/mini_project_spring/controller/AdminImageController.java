package com.example.mini_project_spring.controller;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.mini_project_spring.common.ApiResponse;
import com.example.mini_project_spring.dto.ImageDto;
import com.example.mini_project_spring.service.AdminImageService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/images")
public class AdminImageController {
	
	private final AdminImageService adminImageService;

	  @GetMapping
	  public ResponseEntity<ApiResponse<List<ImageDto>>> list(
			  @RequestParam("targetType") String targetType,   
			  @RequestParam("targetId") Long targetId,         
			  @RequestParam(value = "imageType", required = false) String imageType
	  ) {
	    return ResponseEntity.ok(ApiResponse.success(
	        adminImageService.getImages(targetType, targetId, imageType)
	    ));
	  }

	  // ✅ 대표 없으면 null로 200 내려주기
	  @GetMapping("/primary")
	  public ResponseEntity<ApiResponse<ImageDto>> primary(
			  @RequestParam("targetType") String targetType,  
			  @RequestParam("targetId") Long targetId,        
			  @RequestParam("imageType") String imageType     
	  ) {
	      // Service 호출 시 Long 타입으로 전달됨
	      ImageDto dto = adminImageService.findPrimaryOrNull(targetType, targetId, imageType);
	      return ResponseEntity.ok(ApiResponse.success(dto));
	  }

	  // ✅ 업로드: 여기 value 절대 "/api/admin/images" 쓰면 안됨
	  @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	  public ResponseEntity<ApiResponse<ImageDto>> upload(
	      @RequestPart("file") MultipartFile file,
	      @RequestParam("targetType") String targetType,
	      @RequestParam("targetId") Long targetId,
	      @RequestParam("imageType") String imageType,
	      @RequestParam(name = "isPrimary", defaultValue = "false") boolean isPrimary
	  ) {
	    ImageDto data = adminImageService.upload(file, targetType, targetId, imageType, isPrimary);
	    return ResponseEntity.ok(ApiResponse.success(data, "이미지 업로드 성공"));
	  }

	  // ✅ 대표 교체도 마찬가지
	  @PostMapping(value = "/replace-primary", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	  public ResponseEntity<ApiResponse<ImageDto>> replacePrimary(
	      @RequestPart("file") MultipartFile file,
	      @RequestParam("targetType") String targetType,
	      @RequestParam("targetId") Long targetId,
	      @RequestParam("imageType") String imageType
	  ) {
	    ImageDto data = adminImageService.replacePrimary(file, targetType, targetId, imageType);
	    return ResponseEntity.ok(ApiResponse.success(data, "대표 이미지 교체 성공"));
	  }

	  @PutMapping("/{imageId}/set-primary")
	  public ResponseEntity<ApiResponse<Void>> setPrimary(@PathVariable Long imageId) {
	    adminImageService.setPrimary(imageId);
	    return ResponseEntity.ok(ApiResponse.success(null, "대표 이미지 설정 완료"));
	  }

	  @DeleteMapping("/{imageId}")
	  public ResponseEntity<ApiResponse<Void>> delete(
		  @PathVariable("imageId") Long imageId,
	      @RequestParam(name = "deleteBlob", defaultValue = "false") boolean deleteBlob
	  ) {
	    adminImageService.delete(imageId, deleteBlob);
	    return ResponseEntity.ok(ApiResponse.success(null, "이미지 삭제 완료"));
	  }
}
