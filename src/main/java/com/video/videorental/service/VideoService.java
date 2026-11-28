package com.video.videorental.service;

import com.video.videorental.entity.VideoEntity;
import com.video.videorental.exception.ResourceNotFoundException;
import com.video.videorental.repository.VideoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class VideoService {

    private final VideoRepository videoRepository;

    public List<VideoEntity> getAvailableVideos() {
        return videoRepository.findByAvailableTrue();
    }

    public VideoEntity getVideoById(Long id) {
        return videoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Video not found with id: " + id));
    }

    @Transactional
    public VideoEntity createVideo(VideoEntity video) {
        if (video.getAvailable() == null) {
            video.setAvailable(true);
        }
        return videoRepository.save(video);
    }

    @Transactional
    public VideoEntity updateVideo(Long id, VideoEntity updatedVideo) {
        VideoEntity existing = getVideoById(id);
        existing.setTitle(updatedVideo.getTitle());
        existing.setDirector(updatedVideo.getDirector());
        existing.setGenre(updatedVideo.getGenre());
        if (updatedVideo.getAvailable() != null) {
            existing.setAvailable(updatedVideo.getAvailable());
        }
        return videoRepository.save(existing);
    }

    @Transactional
    public void deleteVideo(Long id) {
        VideoEntity existing = getVideoById(id);
        videoRepository.delete(existing);
    }
}