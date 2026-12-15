package com.spring_boot.tutorial.social_media.user.Dto

import java.time.LocalDateTime

data class UserResponse(
    var id: String?,
    var username: String?,
    var email: String?,
    var bio: String?,
    var name: String?,
    var createdAt: LocalDateTime? = null,
    var updatedAt: LocalDateTime? = null,
    var isDeleted: Boolean? = false
)