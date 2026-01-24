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
    
    public FrontConcertItemDto(Concert c) {

        // 유닛 콘서트면 유닛명, 아니면 그룹명
        if (c.getUnit() != null) {
          this.artistname = c.getUnit().getUnitName(); // MISAMO

          // 유닛색 있으면 유닛색, 없으면 부모(artist) 색
          this.color = (c.getUnit().getColor() != null && !c.getUnit().getColor().isBlank())
              ? c.getUnit().getColor()
              : (c.getUnit().getArtist() != null ? c.getUnit().getArtist().getColor() : null);

        } else {
          this.artistname = (c.getArtist() != null ? c.getArtist().getGroupName() : null);
          this.color = (c.getArtist() != null ? c.getArtist().getColor() : null);
        }

        this.title = c.getTitle();
        this.country = c.getCountry();
        this.date = c.getConcertDate() != null ? c.getConcertDate().toString() : null;
        this.type = c.getType();
      }
}
