package com.example.mini_project_spring.domain;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="images")
public class Image extends BaseTimeEntity {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="image_id")
    private Long imageId;

    @Column(name="target_type")
    private String targetType; // GROUP/MEMBER/ALBUM

    @Column(name="target_id")
    private Long targetId;

    @Column(name="image_type")
    private String imageType;

    @Column(name="original_name")
    private String originalName;

    @Column(name="stored_name")
    private String storedName;

    private String ext;

    @Column(name="mime_type")
    private String mimeType;

    @Column(name="file_size")
    private Long fileSize;

    @Column(name="public_url")
    private String publicUrl;

    @Column(name="storage_path")
    private String storagePath;

    @Column(name="is_primary")
    private Boolean isPrimary;

    @Column(name="valid_to")
    private LocalDateTime validTo;

}
