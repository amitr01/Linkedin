package com.linkedin.Project.postsService.controller;

import com.linkedin.Project.postsService.dto.PostCreateRequestDto;
import com.linkedin.Project.postsService.dto.PostDto;
import com.linkedin.Project.postsService.service.PostService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/core")
public class PostController {

      private final PostService postService;

      @PostMapping
      public ResponseEntity<PostDto> createPost(@RequestBody PostCreateRequestDto postCreateRequestDto,
                                                HttpServletRequest httpServletRequest) {
           PostDto postDto = postService.createPost(postCreateRequestDto, 1L);
           return new ResponseEntity<>(postDto, HttpStatus.CREATED);
      }

      @GetMapping("/{postId}")
      public ResponseEntity<PostDto> getPost(@PathVariable Long postId) {
          PostDto postDto = postService.getPostById(postId);
          return ResponseEntity.ok(postDto);
      }

      @GetMapping("/users/{userId}/allPosts")
      public ResponseEntity<List<PostDto>> getAllPostOfUser(@PathVariable Long userId) {
          List<PostDto> posts = postService.getAllPostsOfUser(userId);
          return ResponseEntity.ok(posts);
      }


}
