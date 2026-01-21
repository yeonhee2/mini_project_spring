package com.example.mini_project_spring.dto.front;

import com.example.mini_project_spring.domain.Concert;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontConcertItemDto {
	
	private String artistname;
    private String color; 
	private String title;
    private String country;
    private String date;
    private String type;
    
    // ✅ Entity → DTO 생성자
    public FrontConcertItemDto(Concert c) {
        this.artistname = c.getArtist().getGroupName();   // 또는 c.getArtistName()
        this.color = c.getArtist().getColor();           
        this.title = c.getTitle();
        this.country = c.getCountry();
        this.date = c.getConcertDate() != null ? c.getConcertDate().toString() : null; // 너 컬럼명에 맞게 수정
        this.type = c.getType();
    }
}
