package com.example.mini_project_spring.dto;

import com.example.mini_project_spring.domain.Image;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor 
@AllArgsConstructor
public class ImageDto {
	
	private Long imageId;
    private String targetType;
    private Long targetId;
    private String imageType;
    private String publicUrl;
    private Boolean isPrimary;
    
    public static ImageDto from(Image i) {
        return new ImageDto(
            i.getImageId(),
            i.getTargetType(),
            i.getTargetId(),
            i.getImageType(),
            i.getPublicUrl(),
            i.getIsPrimary()
        );
    }
}
