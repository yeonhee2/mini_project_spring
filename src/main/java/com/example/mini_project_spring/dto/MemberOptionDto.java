package com.example.mini_project_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class MemberOptionDto {
	
	private Long memberPk;
	private Long artistId;
	private String name;
}
