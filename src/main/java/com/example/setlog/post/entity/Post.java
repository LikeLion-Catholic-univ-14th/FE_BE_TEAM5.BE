package com.example.setlog.post.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 캡션
    private String content;

    // 시간 선택
    @Enumerated(EnumType.STRING)
    private TimeSlot timeSlot;

    // 태그 저장
    @ElementCollection
    @CollectionTable(
            name = "post_tags",
            joinColumns = @JoinColumn(name = "post_id")
    )
    @Column(name = "tag")
    private List<String> tags = new ArrayList<>();
    @ManyToOne
    private User user;
}