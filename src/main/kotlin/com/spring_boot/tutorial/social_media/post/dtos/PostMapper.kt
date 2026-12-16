package com.spring_boot.tutorial.social_media.post.dtos

import com.spring_boot.tutorial.social_media.entity.Post
import com.spring_boot.tutorial.social_media.entity.PostMessage
import com.spring_boot.tutorial.social_media.user.Dto.UserResponse
import com.spring_boot.tutorial.social_media.user.mapper.UserMapper

class PostMapper {
    companion object {
        fun mapPostToResponse(post: Post, likeCount: Int? = 0, commentCount: Int? = 0): PostResponse {
            return PostResponse(
                id = post.id,
                content = post.content,
                userId = post.user?.id,
                user = post.user?.let { u ->
                    UserResponse(
                        id = u.id,
                        username = u.username,
                        email = u.email,
                        bio = u.bio,
                        name = u.name,
                        createdAt = u.createdAt,
                        updatedAt = u.updatedAt,
                        isDeleted = u.isDeleted,
                    )
                },
                likes = likeCount,
                commentCount = commentCount,
                createdAt = post.createdAt,
                updatedAt = post.updatedAt,
                isDeleted = post.isDeleted,
            )
        }

        fun mapPostMessageToResponse(postMessage: PostMessage, replyCount: Int? = 0): PostMessageResponse {
            return PostMessageResponse(
                id = postMessage.id,
                userId = postMessage.user?.id,
                message = postMessage.message,
                replyCount = replyCount,
                user = postMessage.user?.let { u -> UserMapper.mapUserToResponse(u) },
                postId = postMessage.post?.id,
                parentId = postMessage.parent?.id,
                createdAt = postMessage.createdAt,
                updatedAt = postMessage.updatedAt,
                isDeleted = postMessage.isDeleted,
            )
        }

        fun mapPostReplyMessageToResponse(postMessage: PostMessage, replyCount: Int? = 0): PostMessageReplyResponse {
            return PostMessageReplyResponse(
                id = postMessage.id,
                userId = postMessage.user?.id,
                message = postMessage.message,
                user = postMessage.user?.let { u -> UserMapper.mapUserToResponse(u) },
                postId = postMessage.post?.id,
                parentId = postMessage.parent?.id,
                createdAt = postMessage.createdAt,
                updatedAt = postMessage.updatedAt,
                isDeleted = postMessage.isDeleted,
            )
        }
    }
}