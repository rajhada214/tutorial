package com.spring_boot.tutorial.social_media.post.dtos

import com.spring_boot.tutorial.social_media.entity.Post
import com.spring_boot.tutorial.social_media.user.Dto.UserResponse

class PostMapper {
    companion object {
        fun mapPostToResponse(post: Post, likeCount: Int? = 0): PostResponse {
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
                createdAt = post.createdAt,
                updatedAt = post.updatedAt,
                isDeleted = post.isDeleted,
            )
        }
    }
}