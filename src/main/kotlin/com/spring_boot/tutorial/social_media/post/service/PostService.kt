package com.spring_boot.tutorial.social_media.post.service

import com.spring_boot.tutorial.exception.ConstraintViolationException
import com.spring_boot.tutorial.exception.ResourceNotFoundException
import com.spring_boot.tutorial.social_media.entity.Post
import com.spring_boot.tutorial.social_media.post.dtos.CreatePost
import com.spring_boot.tutorial.social_media.post.dtos.PostMapper
import com.spring_boot.tutorial.social_media.post.dtos.PostResponse
import com.spring_boot.tutorial.social_media.post.repository.LikePostRepository
import com.spring_boot.tutorial.social_media.post.repository.PostMessageRepository
import com.spring_boot.tutorial.social_media.post.repository.PostRepository
import com.spring_boot.tutorial.social_media.user.Dto.UserResponse
import com.spring_boot.tutorial.social_media.user.UserRepository
import com.spring_boot.tutorial.social_media.user.mapper.UserMapper
import com.spring_boot.tutorial.utils.AppUtils
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import kotlin.collections.get

@Service
class PostService(
    private val postRepository: PostRepository,
    private val userRepository: UserRepository,
    private val likePostRepository: LikePostRepository,
    private val postMessageRepository: PostMessageRepository
) {
    fun createPost(userId: String, req: CreatePost): PostResponse {
        val isValidUUID = AppUtils.isUUIDValid(userId)

        if (!isValidUUID) {
            throw ConstraintViolationException("Invalid UUID")
        }

        val user = userRepository.findById(userId).orElseThrow {
            ResourceNotFoundException("User does not exist")
        }

        val post = postRepository.save(
            Post(
                user = user,
                content = req.content,
            )
        )
        val postLikes = likePostRepository.countByPost_Id(post.id!!)
        return PostMapper.mapPostToResponse(post = post, postLikes)
    }

    fun updatePost(id: String, req: CreatePost): PostResponse {
        val isValidUUID = AppUtils.isUUIDValid(id)

        if (!isValidUUID) {
            throw ConstraintViolationException("Invalid UUID")
        }
        val post = postRepository.findById(id).orElseThrow {
            ResourceNotFoundException("Post does not exist")
        }
        post.content = req.content
        val updatedPost = postRepository.saveAndFlush(post)
        val postLikes = likePostRepository.countByPost_Id(id)
        return PostMapper.mapPostToResponse(post = updatedPost, likeCount = postLikes)
    }

    @Transactional(readOnly = true)
    fun getPostById(id: String): PostResponse {
        val isValidUUID = AppUtils.isUUIDValid(id)

        if (!isValidUUID) {
            throw ConstraintViolationException("Invalid UUID")
        }

        val post = postRepository.findById(id).orElseThrow {
            ResourceNotFoundException("Post does not exist")
        }

        val postLikes = likePostRepository.countByPost_Id(id)
        return PostMapper.mapPostToResponse(post = post, likeCount = postLikes)
    }

    fun getAllPosts(): List<PostResponse> {
        val posts = postRepository.findAll()
        if (posts.isEmpty()) return emptyList()

        val postIds = posts.mapNotNull { it.id }
        val likeCountByPostIds = getLikesByPostIds(postIds)
        val commentCountsByPostIds = getCommentCountByPostIds(postIds)

        return posts.map { post ->
            val likeCount = likeCountByPostIds[post.id] ?: 0
            val commentCount = commentCountsByPostIds[post.id] ?: 0
            PostMapper.mapPostToResponse(post = post, likeCount = likeCount, commentCount = commentCount)
        }
    }

    fun getPostsByUserId(userId: String): List<PostResponse> {
        val isValidUUID = AppUtils.isUUIDValid(userId)

        if (!isValidUUID) {
            throw ConstraintViolationException("Invalid UUID")
        }
        userRepository.findById(userId).orElseThrow {
            ResourceNotFoundException("User does not found")
        }

        val posts = postRepository.findByUserId(userId)
        if (posts.isEmpty()) return emptyList()
        val postIds = posts.mapNotNull { it.id }
        val likeCountByPostIds = getLikesByPostIds(postIds)
        val commentCountByPostIds = getCommentCountByPostIds(postIds)

        return posts.map { post ->
            val likeCount = likeCountByPostIds[post.id] ?: 0
            val commentCount = commentCountByPostIds[post.id] ?: 0
            PostMapper.mapPostToResponse(post = post, likeCount = likeCount, commentCount = commentCount)
        }
    }

    fun getLikesByPostIds(ids: List<String>): Map<String, Int> {
        return likePostRepository
            .countLikesByPostIds(ids)
            .associate { it.id to it.count }
    }

    fun getCommentCountByPostIds(ids: List<String>): Map<String, Int> {
        return postMessageRepository.countPostMessagesByPostIds(ids)
            .associate { it.id to it.count }
    }

    fun getUsersWhoLikedPost(id: String): List<UserResponse> {
        val isValidUUID = AppUtils.isUUIDValid(id)
        if (!isValidUUID) {
            throw ConstraintViolationException("Invalid UUID")
        }
        val isPostExists = postRepository.existsById(id)

        if(!isPostExists) {
            throw ResourceNotFoundException("Post does not exist")
        }
        val users = likePostRepository.findUserWhoLikedPost(id)
        if (users.isEmpty()) return emptyList()
        return users.map { u ->
            UserMapper.mapUserToResponse(u)
        }
    }
}