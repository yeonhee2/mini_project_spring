package com.example.mini_project_spring.dto.front;

import java.util.List;
import java.util.Map;

import com.example.mini_project_spring.domain.Artist;
import com.example.mini_project_spring.domain.Member;
import com.example.mini_project_spring.domain.Playlist;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FrontPlaylistDto {
	
	private String group;
    private List<FrontPlaylistMemberDto> member;
    
    public FrontPlaylistDto(Artist a, List<Member> members, Map<Long, List<Playlist>> playlistByMemberPk) {
        this.group = a.getGroupName();
        this.member = members.stream()
                .map(m -> new FrontPlaylistMemberDto(
                        m,
                        playlistByMemberPk.getOrDefault(m.getMemberPk(), List.of())
                ))
                .toList();
    }

}
