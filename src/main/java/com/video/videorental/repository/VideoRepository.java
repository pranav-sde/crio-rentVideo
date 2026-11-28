package com.video.videorental.repository;

import com.video.videorental.entity.VideoEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VideoRepository extends JpaRepository<VideoEntity, Long> {

    List<VideoEntity> findByAvailableTrue();
    boolean existsByTitleIgnoreCase(String title);

    boolean existsByTitleIgnoreCaseAndDirectorIgnoreCase(String title, String director);
}