package com.example.mini_project_spring.dto.front;

import com.example.mini_project_spring.domain.Member;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontMemberDto {
	
	private Long id;           // member_id 또는 member_pk
    private String name;
    private String birthday;
    private String type;

    private String color;      // member_color
    private String fontcolor;  // member_font_color
    
    // SNS 주소들
    private String instagram;
    private String youtube;
    private String x;
    private String x2;
    
    public FrontMemberDto(Member m) {
        this.id = m.getMemberId(); // or memberPk
        this.name = m.getName();
        this.birthday = m.getBirthday() != null ? m.getBirthday().toString() : null;
        this.color = m.getMemberColor();
        this.fontcolor = m.getMemberFontColor();

        this.instagram = m.getInstagramUrl();
        this.youtube = m.getYoutubeUrl();
        this.x = m.getXUrl();
        this.x2 = m.getX2Url();
    }
}
