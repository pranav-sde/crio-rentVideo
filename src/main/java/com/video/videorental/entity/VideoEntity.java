package com.video.videorental.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "videos",
        uniqueConstraints = @UniqueConstraint(columnNames = {"title", "director"})
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VideoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String director;

    @Column(nullable = false)
    private String genre;

    @Column(name = "available", nullable = false)
    @Builder.Default
    private Boolean available = true;
}