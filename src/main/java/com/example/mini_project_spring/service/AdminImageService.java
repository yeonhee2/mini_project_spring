package com.example.mini_project_spring.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.example.mini_project_spring.domain.Image;
import com.example.mini_project_spring.dto.ImageDto;
import com.example.mini_project_spring.repository.ImageRepository;
import com.example.mini_project_spring.storage.AzureBlobUploader;
import com.example.mini_project_spring.storage.AzureStorageProps;


import lombok.RequiredArgsConstructor;
import lombok.experimental.var;

@Service
@RequiredArgsConstructor
public class AdminImageService {
	
	
	private final ImageRepository imageRepository;
    private final AzureBlobUploader uploader;
    private final AzureStorageProps props;

    // 조회
    @Transactional(readOnly = true)
    public List<ImageDto> getImages(String targetType, Long targetId, String imageType) {
        List<Image> list = (imageType == null || imageType.isBlank())
                ? imageRepository.findByTargetTypeAndTargetIdAndValidToIsNullOrderByCreatedAtDesc(targetType, targetId)
                : imageRepository.findByTargetTypeAndTargetIdAndImageTypeAndValidToIsNullOrderByCreatedAtDesc(targetType, targetId, imageType);

        return list.stream().map(this::toDto).toList();
    }

    // 대표 1개 조회
    @Transactional(readOnly = true)
    public ImageDto getPrimary(String targetType, Long targetId, String imageType) {
        Image img = imageRepository
                .findFirstByTargetTypeAndTargetIdAndImageTypeAndIsPrimaryTrueAndValidToIsNull(targetType, targetId, imageType)
                .orElseThrow(() -> new IllegalArgumentException("대표 이미지가 없습니다."));
        return toDto(img);
    }
    
    @Transactional(readOnly = true)
    public ImageDto findPrimaryOrNull(String targetType, Long targetId, String imageType) {
        // targetType과 imageType을 검증하거나 대문자로 변환하는 로직을 추가하면 더 안전합니다.
        return imageRepository
            .findFirstByTargetTypeAndTargetIdAndImageTypeAndIsPrimaryTrueAndValidToIsNull(
                targetType, targetId, imageType
            )
            .map(this::toDto)
            .orElse(null);
    }

    // 업로드 (대표처리 포함)
    @Transactional
    public ImageDto upload(MultipartFile file,
                           String targetType,
                           Long targetId,
                           String imageType,
                           boolean isPrimary) {

        validate(file);
        
        targetType = targetType == null ? null : targetType.trim().toUpperCase();
        imageType  = imageType  == null ? null : imageType.trim().toUpperCase();
        
        validateEnums(targetType, imageType);

        String originalName = safe(file.getOriginalFilename());
        String mimeType = safe(file.getContentType());
        Long fileSize = file.getSize();
        String ext = extractExt(originalName, mimeType);
        if (ext == null) ext = "bin";

        String storedName = makeStoredName(ext);

        String base = normalizeBasePath(props.getBasePath()); // "images/"
        String blobPath = base + targetType + "/" + targetId + "/" + imageType + "/" + storedName;

        if (isPrimary) {
            imageRepository.demoteCurrentPrimary(targetType, targetId, imageType);
        }

        var result = uploader.upload(file, blobPath);

        Image saved = imageRepository.save(new Image(
                null,
                targetType,
                targetId,
                imageType,
                originalName,
                storedName,
                ext,
                mimeType,
                fileSize,
                result.publicUrl(),
                result.storagePath(),
                isPrimary,
                null
        ));

        return toDto(saved);
    }

    // 변경(대표 교체): 기존 대표 내리고 새 이미지 업로드 후 대표로
    @Transactional
    public ImageDto replacePrimary(MultipartFile file,
                                  String targetType,
                                  Long targetId,
                                  String imageType) {
        return upload(file, targetType, targetId, imageType, true);
    }

    // 대표를 “기존 이미지 중 하나로” 바꾸기 (업로드 없이)
    @Transactional
    public void setPrimary(Long imageId) {
        Image img = imageRepository.findById(imageId)
                .orElseThrow(() -> new IllegalArgumentException("이미지를 찾을 수 없습니다."));

        imageRepository.demoteCurrentPrimary(img.getTargetType(), img.getTargetId(), img.getImageType());
        imageRepository.promoteToPrimary(img.getImageId());
    }

    // 삭제: DB만 soft delete + (2) Blob도 삭제(원하면)
    @Transactional
    public void delete(Long imageId, boolean deleteBlob) {
        Image img = imageRepository.findById(imageId)
                .orElseThrow(() -> new IllegalArgumentException("이미지를 찾을 수 없습니다."));

        // DB soft delete
        imageRepository.softDelete(imageId);

        // Blob 삭제까지 하고 싶으면 true
        if (deleteBlob && img.getStoragePath() != null) {
            uploader.deleteIfExists(img.getStoragePath());
        }
    }

    // ---------- utils ----------
    private ImageDto toDto(Image i) {
        return new ImageDto(
                i.getImageId(),
                i.getTargetType(),
                i.getTargetId(),
                i.getImageType(),
                i.getPublicUrl(),
                i.getIsPrimary()
        );
    }

    private void validate(MultipartFile file) {
        if (file == null || file.isEmpty()) throw new IllegalArgumentException("파일이 비어있어요.");
        String ct = file.getContentType();
        if (ct == null || !ct.startsWith("image/")) throw new IllegalArgumentException("이미지 파일만 업로드 가능합니다.");
        long max = 10L * 1024 * 1024; // 10MB
        if (file.getSize() > max) throw new IllegalArgumentException("최대 10MB까지 업로드 가능합니다.");
    }
    
    private void validateEnums(String targetType, String imageType) {
        if (targetType == null || !List.of("GROUP","MEMBER","ALBUM","UNIT").contains(targetType)) {
            throw new IllegalArgumentException("targetType은 GROUP/MEMBER/ALBUM만 가능합니다.");
        }
        if (imageType == null || !List.of("LOGO","COVER","PROFILE").contains(imageType)) {
            throw new IllegalArgumentException("imageType은 LOGO/COVER/PROFILE만 가능합니다.");
        }
    }

    private String safe(String s) { return s == null ? null : s.trim(); }

    private String normalizeBasePath(String basePath) {
        if (basePath == null || basePath.isBlank()) return "";
        String bp = basePath.trim();
        bp = bp.replaceAll("^/+", "").replaceAll("/+$", "");
        return bp + "/";
    }

    private String extractExt(String originalName, String contentType) {
        if (originalName != null && originalName.contains(".")) {
            String e = originalName.substring(originalName.lastIndexOf('.') + 1).toLowerCase();
            if (e.length() <= 10) return e;
        }
        if (contentType != null) {
            if (contentType.equalsIgnoreCase("image/png")) return "png";
            if (contentType.equalsIgnoreCase("image/jpeg")) return "jpg";
            if (contentType.equalsIgnoreCase("image/webp")) return "webp";
            if (contentType.equalsIgnoreCase("image/gif")) return "gif";
        }
        return null;
    }

    private String makeStoredName(String ext) {
        String uuid = UUID.randomUUID().toString().replace("-", "");
        return (ext == null || ext.isBlank()) ? uuid : uuid + "." + ext;
    }
}
