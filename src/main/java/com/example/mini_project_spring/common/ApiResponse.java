package com.example.mini_project_spring.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ApiResponse<T> {
	
	private final boolean success;
	private final T data;
	private final String message;
	
	// 성공 ( 데이터 만 )
	public static <T> ApiResponse<T> success(T data) {
		return new ApiResponse<>(true, data, null);
	}
	
	// 성공 ( 데이터 + 메시지 )
	public static <T> ApiResponse<T> success(T data, String message) {
		return new ApiResponse<T>(true, data, message);
	}
	
	// 실패
	public static <T> ApiResponse<T> error(String message) {
		return new ApiResponse<T>(false, null, message);
	}

}
