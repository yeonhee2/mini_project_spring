package com.example.mini_project_spring.dto.front;

import com.example.mini_project_spring.domain.MemberSchedule;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontMemberScheduleItemDto {
	
	private String memname;
    private String color;

    private String skddate;
    private String title;
    private String type;
    
    public FrontMemberScheduleItemDto(MemberSchedule ms) {
        // 멤버 이름 + 컬러
        this.memname = ms.getMember().getName();
        this.color = ms.getMember().getMemberColor(); 
        
        // 아래 3개는 네 엔티티 필드명에 맞게만 조정하면 됨
        this.skddate = ms.getScheduleDate() != null ? ms.getScheduleDate().toString() : null; // or getSkdDate()
        this.title = ms.getTitle();
        this.type = ms.getType();
    }
}
