package com.spring_boot.tutorial.social_media.user.Dto

data class CreateUserRequest(
    var username: String, var name: String, var bio: String, var email: String
)