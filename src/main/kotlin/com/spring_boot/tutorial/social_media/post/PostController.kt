package com.spring_boot.tutorial.social_media.post

import com.spring_boot.tutorial.social_media.post.dtos.CreatePost
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/post")
class PostController(
    private val postService: PostService,
    private val likePostService: LikePostService
) {
    @PostMapping
    fun createPost(
        @RequestParam userId: String,
        @RequestBody post: CreatePost
    ): ResponseEntity<Any> {
        return ResponseEntity(postService.createPost(userId, post), HttpStatus.CREATED)
    }

    @GetMapping("/all")
    fun getPosts(): ResponseEntity<Any> {
        return ResponseEntity.ok(postService.getAllPosts())
    }

    @GetMapping("/user-posts")
    fun getUserPosts(
        @RequestParam userId: String,
    ): ResponseEntity<Any> {
        return ResponseEntity.ok(postService.getPostsByUserId(userId))
    }

    @PatchMapping("/{post_id}")
    fun updatePost(
        @PathVariable("post_id") postId: String,
        @RequestBody req: CreatePost,
    ): ResponseEntity<Any> {
        return ResponseEntity.ok(postService.updatePost(postId, req))
    }

    @GetMapping("/{post_id}")
    fun getPostById(
        @PathVariable("post_id") id: String
    ): ResponseEntity<Any> {
        return ResponseEntity.ok(postService.getPostById(id))
    }

    @PatchMapping("/{post_id}/like")
    fun likePost(
        @PathVariable("post_id") postId: String,
        @RequestParam("user_id") userId: String,
    ): ResponseEntity<Any> {
        return ResponseEntity.ok(likePostService.likePost(postId, userId))
    }

    @PatchMapping("/{post_id}/unlike")
    fun unlikePost(
        @PathVariable("post_id") postId: String,
        @RequestParam("user_id") userId: String,
    ): ResponseEntity<Any> {
        return ResponseEntity.ok(likePostService.unlikePost(postId, userId))
    }

    @GetMapping("/{postId}/likes")
    fun getPostLikes(
        @PathVariable postId: String
    ): ResponseEntity<Any> {
        return ResponseEntity.ok(postService.getUsersWhoLikedPost(postId))
    }
}