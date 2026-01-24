package com.example.mini_project_spring.dto.front;

import com.example.mini_project_spring.domain.GroupSchedule;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontGroupScheduleItemDto {
	
	private String cast;
    private String color;
    private String name;
    private String gpsdate;
    private String type;
    
    public FrontGroupScheduleItemDto(GroupSchedule gs) {
        // ✅ 그룹 컬러 (group schedule은 그룹 기준이라 artist에서 가져오는 게 자연스러움)
        this.color = gs.getArtist().getColor();

        // ✅ 아래 4개는 네 엔티티 필드명에 맞게만 조정하면 됨
        this.cast = gs.getCastName(); // 없으면 gs.getArtist().getGroupName() 등으로 대체 가능
        this.name = gs.getScheduleName(); // or gs.getName()
        this.gpsdate = gs.getScheduleDate() != null ? gs.getScheduleDate().toString() : null; // or getGpsDate()
        this.type = gs.getType(); // or gs.getEventType()
    }
}
