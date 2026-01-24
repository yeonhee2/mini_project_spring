package com.example.mini_project_spring.service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.mini_project_spring.domain.Artist;
import com.example.mini_project_spring.domain.GroupSchedule;
import com.example.mini_project_spring.domain.MemberSchedule;
import com.example.mini_project_spring.dto.front.FrontGroupScheduleDto;
import com.example.mini_project_spring.dto.front.FrontMemberScheduleDto;
import com.example.mini_project_spring.repository.ArtistRepository;
import com.example.mini_project_spring.repository.GroupScheduleRepository;
import com.example.mini_project_spring.repository.MemberScheduleRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FrontScheduleService {
	
	private final ArtistRepository artistRepository;

    private final GroupScheduleRepository groupScheduleRepository;
    private final MemberScheduleRepository memberScheduleRepository;

   
    // =========================
    // Group schedules (ALL)
    // =========================
    public List<FrontGroupScheduleDto> getFrontGroupSchedules() {

        List<Artist> artists = artistRepository.findAllByOrderByDebutDateAsc();

        // ✅ 여기! 레포 메서드명 맞추기
        List<GroupSchedule> schedules =
                groupScheduleRepository.findAllWithArtistOrderByScheduleDateAsc();

        Map<Long, List<GroupSchedule>> map =
                schedules.stream()
                        .collect(Collectors.groupingBy(gs -> gs.getArtist().getArtistId()));

        return artists.stream()
                .map(a -> new FrontGroupScheduleDto(a,
                        map.getOrDefault(a.getArtistId(), List.of())))
                .toList();
    }
    
	 // =========================
	 // Group schedules (ONE group)
	 // =========================
	 public FrontGroupScheduleDto getFrontGroupSchedule(String groupName) {
	
	     Artist artist = artistRepository.findByGroupName(groupName)
	             .orElseThrow(() ->
	                 new IllegalArgumentException("Artist not found: " + groupName)
	             );
	
	     List<GroupSchedule> schedules =
	             groupScheduleRepository.findByGroupNameIgnoreCaseWithArtist(groupName);
	
	     return new FrontGroupScheduleDto(artist, schedules);
	 }

    // =========================
    // Member schedules (ALL)
    // =========================
    public List<FrontMemberScheduleDto> getFrontMemberSchedules() {

        List<Artist> artists = artistRepository.findAllByOrderByDebutDateAsc();

        // ✅ 여기! 레포 메서드명 맞추기
        List<MemberSchedule> schedules =
                memberScheduleRepository.findAllWithMember();

        Map<Long, List<MemberSchedule>> map =
                schedules.stream()
                        .collect(Collectors.groupingBy(ms -> ms.getMember().getArtist().getArtistId()));

        return artists.stream()
                .map(a -> new FrontMemberScheduleDto(a,
                        map.getOrDefault(a.getArtistId(), List.of())))
                .toList();
    }
    
	 // =========================
	 // Member schedules (ONE group)
	 // =========================
	 public FrontMemberScheduleDto getFrontMemberSchedule(String groupName) {
	
	     Artist artist = artistRepository.findByGroupName(groupName)
	             .orElseThrow(() ->
	                 new IllegalArgumentException("Artist not found: " + groupName)
	             );
	
	     List<MemberSchedule> schedules =
	             memberScheduleRepository.findByGroupNameIgnoreCaseWithMember(groupName);
	
	     return new FrontMemberScheduleDto(artist, schedules);
	 }

}
