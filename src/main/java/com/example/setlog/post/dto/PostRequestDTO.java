package com.example.setlog.post.dto;

import com.example.setlog.post.entity.TimeSlot;
import lombok.Getter;

import java.util.List;

@Getter
public class PostRequestDTO {
    private Long userId;
    private String content;
    private TimeSlot timeSlot;
    private List<String> tags;
}
