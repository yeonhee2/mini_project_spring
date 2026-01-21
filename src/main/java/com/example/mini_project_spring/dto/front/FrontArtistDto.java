package com.example.mini_project_spring.dto.front;

import java.util.List;

import com.example.mini_project_spring.domain.Artist;
import com.example.mini_project_spring.domain.Member;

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
    
    public FrontArtistDto(Artist a, List<Member> members) {
    	this.id = a.getArtistId();
    	
    	this.debut = a.getDebutDate() != null ? a.getDebutDate().toString() : null;
        this.group = a.getGroupName();
        this.color = a.getColor();
        this.fontcolor = a.getFontColor();

        this.fanclubname = a.getFanclubName();
        this.fanclubdate = a.getFanclubDate() != null ? a.getFanclubDate().toString() : null;

        this.youtube = a.getYoutubeUrl();
        this.x = a.getXUrl();
        this.instagram = a.getInstagramUrl();
        this.shop = a.getShopUrl();
        this.fans = a.getFansUrl();
        this.tiktok = a.getTiktokUrl();

        this.src = a.getEmbedSrc();

        this.member = members.stream()
                .map(FrontMemberDto::new)
                .toList();
    }
    
}
