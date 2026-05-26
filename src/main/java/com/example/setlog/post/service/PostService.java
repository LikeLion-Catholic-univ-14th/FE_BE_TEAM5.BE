package com.example.setlog.post.service;

import com.example.setlog.post.dto.PostRequestDTO;
import com.example.setlog.post.dto.PostResponseDTO;
import com.example.setlog.post.entity.Post;
import com.example.setlog.post.entity.User;
import com.example.setlog.post.repository.PostRepository;
import com.example.setlog.post.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Transactional
@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostResponseDTO create(PostRequestDTO dto){
        User user= userRepository.findById(dto.getUserId())
                .orElseThrow(()->
                        new RuntimeException("존재하지 않는 사용자"));

        Post post=new Post();
        post.setContent(dto.getContent());
        post.setTimeSlot(dto.getTimeSlot());
        post.setTags(dto.getTags());
        post.setUser(user);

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
    public List<PostResponseDTO> findByUser(Long userId){
        List<Post> posts = postRepository.findByUserId(userId);
        return posts.stream().map(PostResponseDTO::new).toList();
    }
    public PostResponseDTO update(Long id, PostRequestDTO dto){
        Post post=postRepository.findById(id).orElseThrow(()->new RuntimeException("존재하지 않는 게시글입니다."));

        post.setContent(dto.getContent());
        post.setTimeSlot(dto.getTimeSlot());
        post.setTags(dto.getTags());
        postRepository.save(post);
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
