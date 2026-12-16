package com.spring_boot.tutorial.social_media.post.repository

import com.spring_boot.tutorial.social_media.entity.Post
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.time.LocalDateTime

interface PostRepository : JpaRepository<Post, String> {
    fun findByUserId(userId: String): List<Post>

    fun findAllByOrderByCreatedAtDesc(
        pageable: Pageable,
    ): Page<Post>

    @Query(
        """
            SELECT p FROM Post p
            WHERE p.createdAt > :createdAt
            OR (
            p.createdAt = :createdAt
            AND p.id < :id
            )
            ORDER BY p.createdAt DESC, p.id DESC
        """
    )
    fun findNextPage(
        @Param("createdAt") createdAt: LocalDateTime,
        @Param("id") id: String,
        pageable: Pageable,
    ): Page<Post>
}