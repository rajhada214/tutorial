package com.spring_boot.tutorial.social_media.post.dtos

import com.spring_boot.tutorial.social_media.user.Dto.UserResponse
import java.time.LocalDateTime

data class CreatePost(
    var content: String,
)

data class PostResponse(
    var id: String? = null,
    var content: String?,
    var userId: String? = null,
    var user: UserResponse? = null,
    var createdAt: LocalDateTime? = null,
    var updatedAt: LocalDateTime? = null,
    var isDeleted: Boolean? = false,
    var likes: Int? = 0,
)