package com.spring_boot.tutorial.social_media.user.mapper

import com.spring_boot.tutorial.social_media.entity.User
import com.spring_boot.tutorial.social_media.user.Dto.UserResponse

class UserMapper {
    companion object {
        fun mapUserToResponse(user: User): UserResponse {
            return UserResponse(
                id = user.id,
                username = user.username,
                email = user.email,
                bio = user.bio,
                name = user.name,
                createdAt = user.createdAt,
                updatedAt = user.updatedAt,
                isDeleted = user.isDeleted,
            )
        }
    }
}