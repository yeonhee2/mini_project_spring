package com.example.mini_project_spring.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.mini_project_spring.domain.Album;
import com.example.mini_project_spring.domain.AlbumActivity;
import com.example.mini_project_spring.domain.AlbumSubject;
import com.example.mini_project_spring.domain.Artist;
import com.example.mini_project_spring.domain.Image;
import com.example.mini_project_spring.dto.front.FrontActivityItemDto;
import com.example.mini_project_spring.dto.front.FrontAlbumDetailDto;
import com.example.mini_project_spring.dto.front.FrontAlbumDto;
import com.example.mini_project_spring.repository.AlbumActivityRepository;
import com.example.mini_project_spring.repository.AlbumRepository;
import com.example.mini_project_spring.repository.AlbumSubjectRepository;
import com.example.mini_project_spring.repository.ArtistRepository;
import com.example.mini_project_spring.repository.ImageRepository;
import com.example.mini_project_spring.repository.projection.AlbumSubjectRow;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FrontAlbumService {
	
	private final ArtistRepository artistRepository;
    private final AlbumRepository albumRepository;
    private final AlbumSubjectRepository albumSubjectRepository;   // ✅ 추가
    private final AlbumActivityRepository albumActivityRepository;
    private final ImageRepository imageRepository;

    // =========================
    // 1) 전체 앨범 목록 (그룹별)
    // GET /api/front/albums
    // =========================
    public List<FrontAlbumDto> getFrontAlbums() {

        List<Artist> artists = artistRepository.findAllByOrderByDebutDateAsc();
        if (artists.isEmpty()) return List.of();

        List<Long> artistIds = artists.stream()
                .map(Artist::getArtistId)
                .toList();

        // 1) albums 전체 한번에 조회 (artist_id IN)
        // ⚠️ 네 repository 메서드명에 맞게 수정 필요할 수 있음
        List<Album> allAlbums = albumRepository.findByArtist_ArtistIdInOrderByReleaseDateDesc(artistIds);

        // artistId -> albums
        Map<Long, List<Album>> albumMapByArtistId = allAlbums.stream()
                .collect(Collectors.groupingBy(a -> a.getArtist().getArtistId()));

        // 2) albumIds 뽑아서 subjectRow 한번에 조회
        List<Long> albumIds = allAlbums.stream().map(Album::getAlbumId).toList();

        Map<Long, List<AlbumSubjectRow>> subjectRowMapByAlbumId;
        if (albumIds.isEmpty()) {
            subjectRowMapByAlbumId = Map.of();
        } else {
            subjectRowMapByAlbumId = albumSubjectRepository.findSubjectRowsByAlbumIds(albumIds).stream()
                    .collect(Collectors.groupingBy(AlbumSubjectRow::getAlbumId));
        }

        // 3) artist별 DTO로 묶어서 반환
        return artists.stream()
                .map(ar -> new FrontAlbumDto(
                        ar,
                        albumMapByArtistId.getOrDefault(ar.getArtistId(), List.of()),
                        subjectRowMapByAlbumId
                ))
                .toList();
    }
    // =========================
    // 2) 그룹 1개 앨범 목록
    // GET /api/front/albums/{group}
    // =========================
    public FrontAlbumDto getFrontAlbum(String group) {

        Artist artist = artistRepository.findByGroupNameIgnoreCase(group)
            .orElseThrow(() -> new IllegalArgumentException("Artist not found: " + group));

        // ✅ 활동이 있는 albumId만
        List<Long> activeAlbumIds = albumActivityRepository.findActiveAlbumIdsByArtistId(artist.getArtistId());

        if (activeAlbumIds.isEmpty()) {
            return new FrontAlbumDto(artist, List.of(), Map.of());
        }

        // ✅ 활동 있는 앨범만 조회
        List<Album> albums = albumRepository
            .findByAlbumIdInOrderByReleaseDateDesc(activeAlbumIds);

        // subject rows도 그대로
        Map<Long, List<AlbumSubjectRow>> subjectRowMapByAlbumId =
            albumSubjectRepository.findSubjectRowsByAlbumIds(activeAlbumIds).stream()
                .collect(Collectors.groupingBy(AlbumSubjectRow::getAlbumId));

        return new FrontAlbumDto(artist, albums, subjectRowMapByAlbumId);
    }

    // =========================
    // 3) 그룹 최신 앨범 상세 + 활동내역
    // GET /api/front/albums/{group}/detail
    // =========================
    public FrontAlbumDetailDto getLatestAlbumDetail(String group) {

        Artist artist = artistRepository.findByGroupName(group)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 그룹입니다."));

        List<Album> albums =
                albumRepository.findByArtist_ArtistIdOrderByReleaseDateDesc(artist.getArtistId());

        if (albums.isEmpty()) {
            FrontAlbumDetailDto dto = new FrontAlbumDetailDto();
            dto.setName(group);
            dto.setColor(artist.getColor());
            dto.setYoutube(" ");
            dto.setMusicbroadcast(" ");
            dto.setFancam(" ");
            dto.setRadio(" ");
            dto.setTvshow(" ");
            return dto;
        }

        Album latest = albums.get(0);
        return getAlbumDetailByAlbumId(group, latest.getAlbumId());
    }

    // =========================
    // 4) 특정 앨범 상세 + 활동내역
    // GET /api/front/albums/{group}/detail/{albumId}
    // =========================
    public FrontAlbumDetailDto getAlbumDetailByAlbumId(String group, Long albumId) {

        Artist artist = artistRepository.findByGroupName(group)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 그룹입니다."));

        Album album = albumRepository.findById(albumId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 앨범입니다."));

        List<AlbumActivity> activities =
                albumActivityRepository.findByAlbum_AlbumIdOrderBySortOrderAscActivityDateAsc(albumId);

        Map<String, List<FrontActivityItemDto>> map = activities.stream()
                .collect(Collectors.groupingBy(
                        AlbumActivity::getCategory,
                        Collectors.mapping(FrontActivityItemDto::new, Collectors.toList())
                ));

        FrontAlbumDetailDto dto = new FrontAlbumDetailDto();

        // albums 테이블에 있는 값들로 맞춤
        dto.setName(album.getAlbumName());
        List<String> titles = albumSubjectRepository.findTitleNamesByAlbumId(albumId);

        String titleDisplay = (titles == null || titles.isEmpty())
            ? null
            : titles.stream()
                .filter(t -> t != null && !t.isBlank())
                .distinct()
                .collect(Collectors.joining(" / "));

        dto.setTitle(titleDisplay);
        dto.setReleaseDate(album.getReleaseDate() != null ? album.getReleaseDate().toString() : null);

     // ✅ 대표 이미지 = GROUP의 PROFILE (primary + validTo null)
        String imageUrl = imageRepository
            .findFirstByTargetTypeAndTargetIdAndImageTypeAndIsPrimaryTrueAndValidToIsNull(
                "GROUP",
                artist.getArtistId(),
                "PROFILE"
            )
            .map(Image::getPublicUrl)
            .orElse(null);

        // (선택) PROFILE 대표가 없으면 LOGO 대표로 fallback
        if (imageUrl == null) {
            imageUrl = imageRepository
                .findFirstByTargetTypeAndTargetIdAndImageTypeAndIsPrimaryTrueAndValidToIsNull(
                    "GROUP",
                    artist.getArtistId(),
                    "LOGO"
                )
                .map(Image::getPublicUrl)
                .orElse(null);
        }

        dto.setImages(imageUrl);     // ✅ AlbumPage 상단 대표이미지

        dto.setColor(album.getColor() != null ? album.getColor() : artist.getColor());

        dto.setYoutube(FrontAlbumDetailDto.blankOrList(map.get("YOUTUBE")));            // ⚠️ DB category 값 확인!
        dto.setMusicbroadcast(FrontAlbumDetailDto.blankOrList(map.get("MUSIC_BROADCAST")));
        dto.setFancam(FrontAlbumDetailDto.blankOrList(map.get("FANCAM")));
        dto.setRadio(FrontAlbumDetailDto.blankOrList(map.get("RADIO")));
        dto.setTvshow(FrontAlbumDetailDto.blankOrList(map.get("TVSHOW")));

        return dto;
    }
}
