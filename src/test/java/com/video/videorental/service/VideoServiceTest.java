package com.video.videorental.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.video.videorental.entity.VideoEntity;
import com.video.videorental.exception.ResourceNotFoundException;
import com.video.videorental.repository.VideoRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class VideoServiceTest {

    @Mock
    private VideoRepository videoRepository;

    @InjectMocks
    private VideoService videoService;

    @Test
    void getVideoById_shouldThrowResourceNotFoundWhenMissing() {
        when(videoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> videoService.getVideoById(99L));
    }

    @Test
    void createVideo_shouldDefaultAvailableToTrue() {
        VideoEntity input = VideoEntity.builder()
                .title("Inception")
                .director("Christopher Nolan")
                .genre("Sci-Fi")
                .available(null)
                .build();

        when(videoRepository.save(any(VideoEntity.class))).thenAnswer(invocation -> {
            VideoEntity v = invocation.getArgument(0);
            v.setId(1L);
            return v;
        });

        VideoEntity created = videoService.createVideo(input);

        assertEquals(1L, created.getId());
        assertTrue(created.getAvailable());
    }
}