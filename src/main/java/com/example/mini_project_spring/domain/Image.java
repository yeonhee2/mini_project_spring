package com.example.mini_project_spring.domain;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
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

    @Column(name="target_type", nullable = false, length = 20)
    private String targetType; // GROUP/MEMBER/ALBUM

    @Column(name="target_id", nullable = false)
    private Long targetId;

    @Column(name="image_type", nullable = false, length = 20)
    private String imageType;

    @Column(name="original_name", nullable = false, length = 255)
    private String originalName;

    @Column(name="stored_name", nullable = false, length = 255)
    private String storedName;
    
    @Column(name="ext", nullable = false, length = 20)
    private String ext;

    @Column(name="mime_type", nullable = false, length = 100)
    private String mimeType;

    @Column(name="file_size", nullable = false)
    private Long fileSize;

    @Column(name="public_url", nullable = false, length = 1000)
    private String publicUrl;

    @Column(name="storage_path", length = 500)
    private String storagePath;

    @Column(name="is_primary", nullable = false)
    private Boolean isPrimary;

    @Column(name="valid_to")
    private LocalDateTime validTo;
    
    @PrePersist
    void prePersist() {
        if (isPrimary == null) {
            isPrimary = false;
        }
    }

}
