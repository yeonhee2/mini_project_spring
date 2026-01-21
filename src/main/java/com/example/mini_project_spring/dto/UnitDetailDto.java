package com.example.mini_project_spring.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor 
@AllArgsConstructor
public class UnitDetailDto {
	
	private Long unitId;
    private Long artistId;
    private String unitName;

    private ImageDto primaryImage;
    private List<ImageDto> images;

    private List<MemberSimpleDto> members;
}
