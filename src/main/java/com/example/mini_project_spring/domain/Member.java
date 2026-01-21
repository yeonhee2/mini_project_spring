package com.example.mini_project_spring.domain;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="members")
public class Member extends BaseTimeEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="member_pk")
	private Long memberPk;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="artist_id")
    private Artist artist;
	
	@Column(name="member_id")
    private Long memberId;
	
	private String name;

    private LocalDate birthday;
    
    @Column(name="event_type")
    private String eventType;
    
    @Column(name="member_color")
    private String memberColor;

    @Column(name="member_font_color")
    private String memberFontColor;

    @Column(name="instagram_url")
    private String instagramUrl;

    @Column(name="youtube_url")
    private String youtubeUrl;

    @Column(name="x_url")
    private String xUrl;

    @Column(name="x2_url")
    private String x2Url;
	
}
