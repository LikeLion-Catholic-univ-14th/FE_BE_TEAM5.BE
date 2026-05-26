package com.example.setlog.post.dto;
import com.example.setlog.post.entity.Post;
import com.example.setlog.post.entity.TimeSlot;
import lombok.Getter;

import java.util.List;

@Getter
public class PostResponseDTO {
    private Long id;
    private String username;
    private String content;
    private String time;
    private List<String> tags;

    public PostResponseDTO(Post post){
        this.id= post.getId();
        this.username=post.getUser().getUsername();
        this.content=post.getContent();
        this.time=post.getTimeSlot().getTime();
        this.tags=post.getTags();
    }
}
