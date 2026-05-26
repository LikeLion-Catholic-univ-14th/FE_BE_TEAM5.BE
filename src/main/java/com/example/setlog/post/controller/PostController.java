package com.example.setlog.post.controller;

import com.example.setlog.post.dto.PostRequestDTO;
import com.example.setlog.post.dto.PostResponseDTO;
import com.example.setlog.post.entity.Post;
import com.example.setlog.post.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/posts")
public class PostController {
    private final PostService postService;

    @PostMapping
    public PostResponseDTO create(@RequestBody PostRequestDTO dto){
        return postService.create(dto);
    }
    @GetMapping
    public List<PostResponseDTO> findAll(){
        return postService.findAll();
    }
    @GetMapping("/users/{userId}")
    public List<PostResponseDTO> findByUser(@PathVariable Long userId){
        return postService.findByUser(userId);
    }
    @PutMapping("/{id}")
    public PostResponseDTO update(
            @PathVariable Long id,
            @RequestBody PostRequestDTO dto){
        return postService.update(id, dto);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        postService.delete(id);
    }
    @GetMapping("/search")
    public List<PostResponseDTO> search(@RequestParam String tag){
        return postService.searchByTag(tag);
    }
}
