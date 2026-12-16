package com.spring_boot.tutorial.social_media.post.repository

import com.spring_boot.tutorial.social_media.entity.PostMessage
import com.spring_boot.tutorial.social_media.entity.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param

interface PostMessageRepository: JpaRepository<PostMessage, String> {
    fun findByPost_Id(
        postId: String,
    ): List<PostMessage>

    fun findByPost_IdAndParentIsNull(postId: String): List<PostMessage>

    fun countByPost_IdAndParentIsNull(postId: String): Int

    fun findByParent_Id(parentId: String): List<PostMessage>

    fun countByParent_IdAndParentIsNotNull(parentId: String): Int

    @Query(
        """
            SELECT pm.post.id as id, COUNT(pm) AS count
            FROM PostMessage pm
            WHERE pm.post.id IN :postIds
            AND pm.parent IS NULL
            GROUP BY pm.post.id
        """
    )
    fun countPostMessagesByPostIds(@Param("postIds") postIds: List<String>): List<PostLikeCount>

    @Query(
        """
            SELECT pm.parent.id as id, COUNT(pm) AS count
            FROM PostMessage pm
            WHERE pm.post.id = :postId
            AND pm.parent.id IN :parentIds
            AND pm.parent IS NOT NULL
            GROUP BY pm.parent.id
        """
    )
    fun countPostReplyMessagesByParentIds(@Param("postId") postId: String, @Param("parentIds") parentIds: List<String>): List<PostLikeCount>

    fun user(user: User): MutableList<PostMessage>
}