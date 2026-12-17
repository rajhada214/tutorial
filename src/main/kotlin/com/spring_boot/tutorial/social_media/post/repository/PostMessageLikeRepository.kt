package com.spring_boot.tutorial.social_media.post.repository

import com.spring_boot.tutorial.social_media.entity.PostMessageLike
import com.spring_boot.tutorial.social_media.entity.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
interface PostMessageLikeRepository : JpaRepository<PostMessageLike, String> {
    fun existsByPostMessage_IdAndUser_Id(
        postMessageId: String,
        userId: String
    ): Boolean

    fun findByPostMessage_IdAndUser_Id(
        postMessageId: String,
        userId: String
    ): PostMessageLike?

    fun countByPostMessage_Id(postMessageId: String): Int

    @Query(
        """
            SELECT pml.postMessage.id as id, COUNT(pml) AS count
            FROM PostMessageLike pml
            WHERE pml.postMessage.id IN :messageIds
            GROUP BY pml.postMessage.id
        """
    )
    fun countLikesByMessageIds(@Param("messageIds") messageIds: List<String>): List<PostMessageLikeCount>

    @Query(
        """
            SELECT pml.user
            FROM PostMessageLike pml
            WHERE pml.postMessage.id = :messageId
        """
    )
    fun findUsersWhoLikedMessage(@Param("messageId") messageId: String): List<User>
}

class PostMessageLikeMapper {
    companion object {
        fun mapToResponse(postMessageLike: PostMessageLike, isLiked: Boolean = false): PostMessageLikeResponse {
            return PostMessageLikeResponse(
                id = postMessageLike.id,
                postMessageId = postMessageLike.postMessage?.id,
                userId = postMessageLike.user?.id,
                isLiked = isLiked,
                createdAt = postMessageLike.createdAt,
                updatedAt = postMessageLike.updatedAt,
                isDeleted = postMessageLike.isDeleted,
            )
        }
    }
}

interface PostMessageLikeCount {
    val id: String
    val count: Int
}

class PostMessageLikeResponse(
    var id: String? = null,
    var postMessageId: String? = null,
    var userId: String? = null,
    var isLiked: Boolean? = false,
    var createdAt: LocalDateTime? = null,
    var updatedAt: LocalDateTime? = null,
    var isDeleted: Boolean? = false
)
