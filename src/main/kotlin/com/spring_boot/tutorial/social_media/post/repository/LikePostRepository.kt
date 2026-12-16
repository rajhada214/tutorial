package com.spring_boot.tutorial.social_media.post.repository

import com.spring_boot.tutorial.social_media.entity.PostLike
import com.spring_boot.tutorial.social_media.entity.User
import com.spring_boot.tutorial.social_media.user.Dto.UserResponse
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDateTime

@Repository
interface LikePostRepository : JpaRepository<PostLike, String> {
    fun existsByPost_IdAndUser_Id(
        postId: String,
        userId: String
    ): Boolean

    fun findByPost_IdAndUser_Id(
        postId: String,
        userId: String
    ): PostLike?

    fun countByPost_Id(postId: String): Int

    @Query(
        """
            SELECT pl.post.id as id, COUNT(pl) AS count
            FROM PostLike pl
            WHERE pl.post.id IN :postIds
            GROUP BY pl.post.id
        """
    )
    fun countLikesByPostIds(@Param("postIds") postIds: List<String>): List<PostLikeCount>

    @Query(
        """
            SELECT pl.user
            FROM PostLike pl
            WHERE pl.post.id = :postId
        """
    )
    fun findUserWhoLikedPost(postId: String): List<User>

    @Query(
        """
            SELECT EXISTS(
            SELECT 1 FROM PostLike pl WHERE pl.post.id = :postId AND pl.user.id = :userId
            )
        """
    )
    fun isUserLiked(@Param("postId") postId: String, @Param("userId") userId: String): Boolean
}


class PostLikeMapper {
    companion object {
        fun mapPostLikeToResponse(postLike: PostLike, isLiked: Boolean = false): PostLikeResponse {
            return PostLikeResponse(
                id = postLike.id,
                postId = postLike.post?.id,
                userId = postLike.user?.id,
                isLiked = isLiked,
                createdAt = postLike.createdAt,
                updatedAt = postLike.updatedAt,
                isDeleted = postLike.isDeleted,
            )
        }
    }
}

interface PostLikeCount {
    val id: String
    val count: Int
}

class PostLikeResponse(
    var id: String? = null,
    var postId: String? = null,
    var userId: String? = null,
    var isLiked: Boolean? = false,
    var createdAt: LocalDateTime? = null,
    var updatedAt: LocalDateTime? = null,
    var isDeleted: Boolean? = false
)

class PostLikeUserResponse(
    var id: String? = null,
    var postId: String? = null,
    var userId: String? = null,
    val user: UserResponse? = null,
    var isLiked: Boolean? = false,
    var createdAt: LocalDateTime? = null,
    var updatedAt: LocalDateTime? = null,
    var isDeleted: Boolean? = false
)