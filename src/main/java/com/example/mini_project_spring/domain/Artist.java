package com.example.mini_project_spring.domain;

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
@Table(name="artists")
public class Artist extends BaseTimeEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="artist_id")
    private Long artistId;
	
	@Column(name="group_name")
	private String groupName;

	@Column(name="debut_date")
	private java.time.LocalDate debutDate;

	private String color;

	@Column(name="font_color")
	private String fontColor;

	@Column(name="fanclub_name")
	private String fanclubName;

	@Column(name="fanclub_date")
	private java.time.LocalDate fanclubDate;

	@Column(name="event_type")
	private String eventType;

	@Column(name="youtube_url")
	private String youtubeUrl;

	@Column(name="x_url")
	private String xUrl;

	@Column(name="instagram_url")
	private String instagramUrl;

    @Column(name="shop_url")
	private String shopUrl;

	@Column(name="fans_url")
	private String fansUrl;

	@Column(name="tiktok_url")
	private String tiktokUrl;

	@Column(name="embed_src")
	private String embedSrc;

}
