package com.example.mini_project_spring.dto.front;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontArtistDto {

	private Long id;          // (프론트 json의 id)
    private String debut;     // "YYYY-MM-DD"
    private String group;     // group_name
    private String color;
    private String fontcolor;

    private String fanclubname;
    private String fanclubdate;
    private String type;

    private String youtube;
    private String x;
    private String instagram;
    private String shop;
    private String fans;
    private String tiktok;

    private String src;       // embed_src

    private List<FrontMemberDto> member; // 멤버 배열
}
