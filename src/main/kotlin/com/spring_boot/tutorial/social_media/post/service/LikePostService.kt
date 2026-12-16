package com.spring_boot.tutorial.social_media.post.service

import com.spring_boot.tutorial.exception.ConstraintViolationException
import com.spring_boot.tutorial.exception.ResourceNotFoundException
import com.spring_boot.tutorial.social_media.entity.PostLike
import com.spring_boot.tutorial.social_media.post.repository.LikePostRepository
import com.spring_boot.tutorial.social_media.post.repository.PostLikeMapper
import com.spring_boot.tutorial.social_media.post.repository.PostLikeResponse
import com.spring_boot.tutorial.social_media.post.repository.PostRepository
import com.spring_boot.tutorial.social_media.user.UserRepository
import com.spring_boot.tutorial.utils.AppUtils
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service

@Service
class LikePostService(
    private val likePostRepository: LikePostRepository,
    private val userRepository: UserRepository,
    private val postRepository: PostRepository
) {

    @Transactional
    fun likePost(postId: String, userId: String): PostLikeResponse {
        val isValidUserUUID = AppUtils.isUUIDValid(userId)

        if (!isValidUserUUID) {
            throw ConstraintViolationException("Invalid User UUID")
        }

        val user = userRepository.findById(userId).orElseThrow {
            ResourceNotFoundException("User does not exist")
        }

        val isValidPostUUID = AppUtils.isUUIDValid(postId)

        if (!isValidPostUUID) {
            throw ConstraintViolationException("Invalid Post UUID")
        }

        val post = postRepository.findById(postId).orElseThrow {
            ResourceNotFoundException("Post does not exist")
        }

        val isAlreadyLike = likePostRepository.existsByPost_IdAndUser_Id(postId, userId)
        if(isAlreadyLike) {
            throw ConstraintViolationException("User already liked this post")
        }

        val response = likePostRepository.saveAndFlush(
            PostLike(
                user = user,
                post = post
            )
        )

        return PostLikeMapper.mapPostLikeToResponse(response, true)

    }

    @Transactional
    fun unlikePost(postId: String, userId: String): PostLikeResponse {
        val isValidUserUUID = AppUtils.isUUIDValid(userId)
        if (!isValidUserUUID) {
            throw ConstraintViolationException("Invalid User UUID")
        }

        val isValidPostUUID = AppUtils.isUUIDValid(postId)
        if (!isValidPostUUID) {
            throw ConstraintViolationException("Invalid Post UUID")
        }

        val findLikePost = likePostRepository.findByPost_IdAndUser_Id(postId, userId)
            ?: throw ConstraintViolationException("User not liked this post")

        likePostRepository.delete(findLikePost)

        return PostLikeMapper.mapPostLikeToResponse(findLikePost, false)
    }
}