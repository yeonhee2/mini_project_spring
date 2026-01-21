package com.example.mini_project_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor 
@AllArgsConstructor
public class UnitSimpleDto {
	
	private Long unitId;
    private Long artistId;
    private String unitName;
    private String color;
    private String fontColor;
    private Boolean isActive;
}
