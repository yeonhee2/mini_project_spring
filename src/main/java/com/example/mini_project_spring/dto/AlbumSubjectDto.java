package com.example.mini_project_spring.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor 
@AllArgsConstructor
public class AlbumSubjectDto {
	
	private Long id;
    private Long albumId;

    private String subjectType; // GROUP/MEMBER/UNIT
    private String titleName;

    private Long subjectArtistId;
    private Long subjectMemberPk;
    private Long subjectUnitId;
}
