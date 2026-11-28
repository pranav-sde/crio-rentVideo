package com.video.videorental.controller;

import com.video.videorental.entity.VideoEntity;
import com.video.videorental.service.VideoService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/videos")
@RequiredArgsConstructor
public class VideoController {

    private final VideoService videoService;

    @GetMapping
    public ResponseEntity<List<VideoEntity>> getAvailableVideos() {
        return ResponseEntity.ok(videoService.getAvailableVideos());
    }

    @PostMapping
    @PreAuthorize("hasRole(['ADMIN')")
    public ResponseEntity<VideoEntity> createVideo(@RequestBody VideoEntity video) {
        VideoEntity created = videoService.createVideo(video);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole(['ADMIN')")
    public ResponseEntity<VideoEntity> updateVideo(@PathVariable Long id,
                                                   @RequestBody VideoEntity video) {
        return ResponseEntity.ok(videoService.updateVideo(id, video));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole(['ADMIN')")
    public ResponseEntity<Void> deleteVideo(@PathVariable Long id) {
        videoService.deleteVideo(id);
        return ResponseEntity.noContent().build();
    }
}