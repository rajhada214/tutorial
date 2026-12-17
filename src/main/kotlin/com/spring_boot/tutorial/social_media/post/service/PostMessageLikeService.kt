package com.spring_boot.tutorial.social_media.post.service

import com.spring_boot.tutorial.exception.ConstraintViolationException
import com.spring_boot.tutorial.exception.ResourceNotFoundException
import com.spring_boot.tutorial.social_media.entity.PostMessageLike
import com.spring_boot.tutorial.social_media.post.repository.PostMessageLikeMapper
import com.spring_boot.tutorial.social_media.post.repository.PostMessageLikeRepository
import com.spring_boot.tutorial.social_media.post.repository.PostMessageLikeResponse
import com.spring_boot.tutorial.social_media.post.repository.PostMessageRepository
import com.spring_boot.tutorial.social_media.user.UserRepository
import com.spring_boot.tutorial.utils.AppUtils
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service

@Service
class PostMessageLikeService(
    private val postMessageLikeRepository: PostMessageLikeRepository,
    private val userRepository: UserRepository,
    private val postMessageRepository: PostMessageRepository
) {

    @Transactional
    fun likePostMessage(messageId: String, userId: String): PostMessageLikeResponse {
        if (!AppUtils.isUUIDValid(userId)) {
            throw ConstraintViolationException("Invalid User UUID")
        }

        val user = userRepository.findById(userId).orElseThrow {
            ResourceNotFoundException("User does not exist")
        }

        if (!AppUtils.isUUIDValid(messageId)) {
            throw ConstraintViolationException("Invalid Post Message UUID")
        }

        val postMessage = postMessageRepository.findById(messageId).orElseThrow {
            ResourceNotFoundException("Post message does not exist")
        }

        val isAlreadyLiked = postMessageLikeRepository.existsByPostMessage_IdAndUser_Id(messageId, userId)
        if (isAlreadyLiked) {
            throw ConstraintViolationException("User already liked this post message")
        }

        val saved = postMessageLikeRepository.saveAndFlush(
            PostMessageLike(
                user = user,
                postMessage = postMessage
            )
        )

        return PostMessageLikeMapper.mapToResponse(saved, true)
    }

    @Transactional
    fun unlikePostMessage(messageId: String, userId: String): PostMessageLikeResponse {
        if (!AppUtils.isUUIDValid(userId)) {
            throw ConstraintViolationException("Invalid User UUID")
        }

        if (!AppUtils.isUUIDValid(messageId)) {
            throw ConstraintViolationException("Invalid Post Message UUID")
        }

        val existingLike = postMessageLikeRepository.findByPostMessage_IdAndUser_Id(messageId, userId)
            ?: throw ConstraintViolationException("User has not liked this post message")

        postMessageLikeRepository.delete(existingLike)

        return PostMessageLikeMapper.mapToResponse(existingLike, false)
    }
}
