package com.spring_boot.tutorial.social_media.post.controller

import com.spring_boot.tutorial.social_media.post.service.PostService
import com.spring_boot.tutorial.social_media.post.dtos.CreatePost
import com.spring_boot.tutorial.social_media.post.dtos.CreatePostMessageRequest
import com.spring_boot.tutorial.social_media.post.service.LikePostService
import com.spring_boot.tutorial.social_media.post.service.PostMessageLikeService
import com.spring_boot.tutorial.social_media.post.service.PostMessageService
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
    private val likePostService: LikePostService,
    private val postMessageService: PostMessageService,
    private val postMessageLikeService: PostMessageLikeService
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

    @PatchMapping("/messages/{message_id}/like")
    fun likePostMessage(
        @PathVariable("message_id") messageId: String,
        @RequestParam("user_id") userId: String,
    ): ResponseEntity<Any> {
        return ResponseEntity.ok(postMessageLikeService.likePostMessage(messageId, userId))
    }

    @PatchMapping("/messages/{message_id}/unlike")
    fun unlikePostMessage(
        @PathVariable("message_id") messageId: String,
        @RequestParam("user_id") userId: String,
    ): ResponseEntity<Any> {
        return ResponseEntity.ok(postMessageLikeService.unlikePostMessage(messageId, userId))
    }

    @PostMapping("/{post_id}/message")
    fun addPostComment(
        @PathVariable("post_id") postId: String,
        @RequestParam("user_id") userId: String,
        @RequestBody req: CreatePostMessageRequest
    ): ResponseEntity<Any> {
        val savedMessage = postMessageService.addPostMessage(userId = userId, postId = postId, postMessage = req)
        return ResponseEntity(savedMessage, HttpStatus.CREATED)
    }

    @GetMapping("/{post_id}/messages")
    fun getPostMessages(
        @PathVariable("post_id") postId: String,
    ): ResponseEntity<Any> {
        return ResponseEntity.ok(postMessageService.getPostMessage(postId = postId))
    }

    @GetMapping("/{post_id}/replies")
    fun getPostMessages(
        @PathVariable("post_id") postId: String,
        @RequestParam("parent_id") parentId: String,
    ): ResponseEntity<Any> {
        return ResponseEntity.ok(postMessageService.getSubMessage(postId = postId, parentId = parentId))
    }
}