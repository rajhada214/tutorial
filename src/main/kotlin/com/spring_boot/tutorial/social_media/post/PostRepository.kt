package com.spring_boot.tutorial.social_media.post

import com.spring_boot.tutorial.social_media.entity.Post
import org.springframework.data.jpa.repository.JpaRepository

interface PostRepository : JpaRepository<Post, String> {
    fun findByUserId(userId: String): List<Post>
}