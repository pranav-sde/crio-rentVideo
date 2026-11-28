package com.video.videorental.service;

import com.video.videorental.entity.VideoEntity;
import com.video.videorental.exception.DuplicateResourceException;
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
        String cleanTitle = video.getTitle() != null ? video.getTitle().trim() : "";
        String cleanDirector = video.getDirector() != null ? video.getDirector().trim() : "";

        if (videoRepository.existsByTitleIgnoreCaseAndDirectorIgnoreCase(cleanTitle, cleanDirector)) {
            throw new DuplicateResourceException(
                    "Video already exists with title '" + cleanTitle + "' by director '" + cleanDirector + "'"
            );
        }

        video.setTitle(cleanTitle);
        video.setDirector(cleanDirector);
        if (video.getAvailable() == null) {
            video.setAvailable(true);
        }

        return videoRepository.save(video);
    }

    @Transactional
    public VideoEntity updateVideo(Long id, VideoEntity updatedVideo) {
        VideoEntity existing = getVideoById(id);
        if(existing == null)
            throw new ResourceNotFoundException("Video Not Found.");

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
        if(existing == null)
            throw new ResourceNotFoundException("Video Not Found.");

        videoRepository.delete(existing);
    }
}