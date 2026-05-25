package com.example.setlog.post.service;

import com.example.setlog.post.dto.PostRequestDTO;
import com.example.setlog.post.dto.PostResponseDTO;
import com.example.setlog.post.entity.Post;
import com.example.setlog.post.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Transactional
@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;

    public PostResponseDTO create(PostRequestDTO dto){
        Post post=new Post();
        post.setContent(dto.getContent());
        post.setTimeSlot(dto.getTimeSlot());
        post.setTags(dto.getTags());

        return new PostResponseDTO(
                postRepository.save(post)
        );
    }
    public List<PostResponseDTO> findAll(){
        return postRepository.findAll()
                .stream()
                .map(PostResponseDTO::new)
                .toList();
    }
    public PostResponseDTO findById(Long id){
        Post post=postRepository.findById(id).orElseThrow(()->new RuntimeException("post not found"));
        return new PostResponseDTO(post);
    }
    public PostResponseDTO update(Long id, PostRequestDTO dto){
        Post post=postRepository.findById(id).orElseThrow(()->new RuntimeException("존재하지 않는 게시글입니다."));

        post.setContent(dto.getContent());
        post.setTimeSlot(dto.getTimeSlot());
        post.setTags(dto.getTags());
        return new PostResponseDTO(post);
    }
    public void delete(Long id){
        postRepository.deleteById(id);
    }
    public List<PostResponseDTO> searchByTag(String tag){
        return postRepository.findByTagsContaining(tag)
                .stream()
                .map(PostResponseDTO::new)
                .toList();
    }
}
