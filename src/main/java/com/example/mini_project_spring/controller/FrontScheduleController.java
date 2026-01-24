package com.example.mini_project_spring.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.mini_project_spring.common.ApiResponse;
import com.example.mini_project_spring.dto.front.FrontGroupScheduleDto;
import com.example.mini_project_spring.dto.front.FrontMemberScheduleDto;
import com.example.mini_project_spring.service.FrontScheduleService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/front/schedules")
public class FrontScheduleController {
	
	private final FrontScheduleService frontScheduleService;

    // =========================
    // Group schedules
    // =========================
    @GetMapping("/group")
    public ApiResponse<List<FrontGroupScheduleDto>> getGroupSchedules() {
        return ApiResponse.success(frontScheduleService.getFrontGroupSchedules());
    }
    
    @GetMapping("/group/{group}")
    public ApiResponse<FrontGroupScheduleDto> getGroupSchedule(@PathVariable String group) {
        return ApiResponse.success(frontScheduleService.getFrontGroupSchedule(group));
    }

   

    // =========================
    // Member schedules
    // =========================
    @GetMapping("/member")
    public ApiResponse<List<FrontMemberScheduleDto>> getMemberSchedules() {
        return ApiResponse.success(frontScheduleService.getFrontMemberSchedules());
    }
    
    @GetMapping("/member/{group}")
    public ApiResponse<FrontMemberScheduleDto> getMemberSchedule(@PathVariable String group) {
        return ApiResponse.success(frontScheduleService.getFrontMemberSchedule(group));
    }

    
}
