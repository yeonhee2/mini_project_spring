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
@Table(name="group_schedules")
public class GroupSchedule extends BaseTimeEntity {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="schedule_id")
    private Long scheduleId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="artist_id")
    private Artist artist;

    // unit_id는 null 가능이라면 optional
    @Column(name="unit_id")
    private Long unitId;

    @Column(name="cast_name")
    private String castName;

    @Column(name="schedule_name")
    private String scheduleName;

    @Column(name="schedule_date")
    private LocalDate scheduleDate;

    private String type;

    @Column(name="event_key")
    private String eventKey;
	
}
