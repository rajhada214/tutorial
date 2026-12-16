package com.spring_boot.tutorial.social_media.post.service

import com.spring_boot.tutorial.exception.ConstraintViolationException
import com.spring_boot.tutorial.exception.ResourceNotFoundException
import com.spring_boot.tutorial.social_media.entity.PostMessage
import com.spring_boot.tutorial.social_media.post.dtos.CreatePostMessageRequest
import com.spring_boot.tutorial.social_media.post.dtos.PostMapper
import com.spring_boot.tutorial.social_media.post.dtos.PostMessageReplyResponse
import com.spring_boot.tutorial.social_media.post.dtos.PostMessageResponse
import com.spring_boot.tutorial.social_media.post.repository.PostMessageRepository
import com.spring_boot.tutorial.social_media.post.repository.PostRepository
import com.spring_boot.tutorial.social_media.user.UserRepository
import com.spring_boot.tutorial.utils.AppUtils
import org.springframework.stereotype.Service

@Service
class PostMessageService(
    private val postMessageRepository: PostMessageRepository,
    private val userRepository: UserRepository,
    private val postRepository: PostRepository,
) {
    fun addPostMessage(userId: String, postId: String, postMessage: CreatePostMessageRequest): PostMessageResponse {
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

        val parentPostId = postMessage.parentId

        val parentMessage = if (!parentPostId.isNullOrBlank()) {
            val isValidMessageUUID = AppUtils.isUUIDValid(parentPostId)
            if (!isValidMessageUUID) {
                throw ConstraintViolationException("Invalid Post Message UUID")
            }
            postMessageRepository.findById(parentPostId).orElseThrow {
                ResourceNotFoundException("Post message does not exist")
            }
        } else null

        if (postMessage.message.isBlank()) {
            throw ConstraintViolationException("Message is blank")
        }

        val savedMessage = postMessageRepository.saveAndFlush(
            PostMessage(
                user = user,
                post = post,
                parent = parentMessage,
                message = postMessage.message
            )
        )
        return PostMapper.mapPostMessageToResponse(savedMessage)
    }

    fun getPostMessage(postId: String): List<PostMessageResponse> {
        val isValidPostUUID = AppUtils.isUUIDValid(postId)
        if (!isValidPostUUID) {
            throw ConstraintViolationException("Invalid Post UUID")
        }
        val postsComments = postMessageRepository.findByPost_IdAndParentIsNull(postId = postId)
        if (postsComments.isEmpty()) return emptyList()

        val parentIds = postsComments.mapNotNull { it.id }
        if(parentIds.isEmpty()) return emptyList()
        val commentReplyCount = getReplyCommentCountByParentMessageIds(postId, parentIds)
        return postsComments.map { pm ->
            val replyCount = commentReplyCount[pm.id] ?: 0
            PostMapper.mapPostMessageToResponse(postMessage = pm, replyCount = replyCount)
        }
    }

    fun getSubMessage(parentId: String, postId: String): List<PostMessageReplyResponse> {
        val isValidPostUUID = AppUtils.isUUIDValid(postId)
        if (!isValidPostUUID) {
            throw ConstraintViolationException("Invalid Post UUID")
        }
        val isValidParentUUID = AppUtils.isUUIDValid(parentId)
        if (!isValidParentUUID) {
            throw ConstraintViolationException("Invalid message UUID")
        }

        val messages = postMessageRepository.findByParent_Id(parentId)
        return messages.map { pm ->
            PostMapper.mapPostReplyMessageToResponse(pm)
        }
    }

    fun getReplyCommentCountByParentMessageIds(postId: String, ids: List<String>): Map<String, Int> {
        return postMessageRepository.countPostReplyMessagesByParentIds(postId = postId, parentIds = ids)
            .associate { it.id to it.count }
    }
}