package com.example.mini_project_spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mini_project_spring.domain.AlbumSubject;

@Repository
public interface AlbumSubjectRepository extends JpaRepository<AlbumSubject, Long> {

}
