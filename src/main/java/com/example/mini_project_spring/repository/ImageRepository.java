package com.example.mini_project_spring.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.mini_project_spring.domain.Image;

import jakarta.transaction.Transactional;

@Repository
public interface ImageRepository extends JpaRepository<Image, Long> {
	
	//  특정 대상의 전체 이미지 (최신순)
    List<Image> findByTargetTypeAndTargetIdAndValidToIsNullOrderByCreatedAtDesc(String targetType, Long targetId);

    //  특정 대상 + imageType(예: LOGO/PROFILE/COVER) 목록
    List<Image> findByTargetTypeAndTargetIdAndImageTypeAndValidToIsNullOrderByCreatedAtDesc(
            String targetType, Long targetId, String imageType);

    //  대표 이미지 1개 (validTo = null & isPrimary = true)
    Optional<Image> findFirstByTargetTypeAndTargetIdAndImageTypeAndIsPrimaryTrueAndValidToIsNull(
            String targetType, Long targetId, String imageType);
    
    List<Image> findByTargetTypeAndImageType(String targetType, String imageType);

    // 여러 타입/여러 id 한번에 가져오고 싶으면 이것도 추천
    List<Image> findByTargetTypeAndImageTypeAndTargetIdIn(
        String targetType, String imageType, List<Long> targetIds);

    //  현재 대표 내리기 (대표 교체할 때 사용)
    @Modifying
    @Transactional
    @Query("""
        update Image i
           set i.isPrimary = false,
               i.validTo = CURRENT_TIMESTAMP
         where i.targetType = :targetType
           and i.targetId = :targetId
           and i.imageType = :imageType
           and i.isPrimary = true
           and i.validTo is null
    """)
    int demoteCurrentPrimary(@Param("targetType") String targetType,
                             @Param("targetId") Long targetId,
                             @Param("imageType") String imageType);

    // 특정 이미지 1개를 대표로 올리기
    @Modifying
    @Transactional
    @Query("""
        update Image i
           set i.isPrimary = true,
               i.validTo = null
         where i.imageId = :imageId
    """)
    int promoteToPrimary(@Param("imageId") Long imageId);

    // Soft delete (DB 기록 유지하고 만료 처리)
    @Modifying
    @Transactional
    @Query("""
        update Image i
           set i.validTo = CURRENT_TIMESTAMP,
               i.isPrimary = false
         where i.imageId = :imageId
    """)
    int softDelete(@Param("imageId") Long imageId);

    // active(만료되지 않은) 이미지만 가져오기
    @Query("""
        select i from Image i
         where i.targetType = :targetType
           and i.targetId = :targetId
           and i.validTo is null
         order by i.createdAt desc
    """)
    List<Image> findActiveImages(@Param("targetType") String targetType,
                                 @Param("targetId") Long targetId);
}
