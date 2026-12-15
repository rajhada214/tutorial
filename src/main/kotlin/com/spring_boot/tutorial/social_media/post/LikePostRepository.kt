package com.spring_boot.tutorial.social_media.post

import com.spring_boot.tutorial.exception.ConstraintViolationException
import com.spring_boot.tutorial.exception.ResourceNotFoundException
import com.spring_boot.tutorial.social_media.entity.PostLike
import com.spring_boot.tutorial.social_media.entity.User
import com.spring_boot.tutorial.social_media.user.Dto.UserResponse
import com.spring_boot.tutorial.social_media.user.UserRepository
import com.spring_boot.tutorial.utils.AppUtils
import jakarta.transaction.Transactional
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.util.UUID

@Service
class LikePostService(
    private val likePostRepository: LikePostRepository,
    private val userRepository: UserRepository,
    private val postRepository: PostRepository
) {

    @Transactional
    fun likePost(postId: String, userId: String): PostLikeResponse {
        val isValidUserUUID = AppUtils.isUUIDValid(userId)

        if (!isValidUserUUID) {
            throw ConstraintViolationException("Invalid User UUID")
        }

        val user = userRepository.findById(userId).orElseThrow {
            ResourceNotFoundException("User does not exist")
        }

        val isValidPostUUID = AppUtils.isUUIDValid(postId)

        if (!isValidPostUUID) {
            throw ConstraintViolationException("Invalid Post UUID")
        }

        val post = postRepository.findById(postId).orElseThrow {
            ResourceNotFoundException("Post does not exist")
        }

        val isAlreadyLike = likePostRepository.existsByPost_IdAndUser_Id(postId, userId)
        if(isAlreadyLike) {
            throw ConstraintViolationException("User already liked this post")
        }

        val response = likePostRepository.saveAndFlush(
            PostLike(
                user = user,
                post = post
            )
        )

        return PostLikeMapper.mapPostLikeToResponse(response, true)

    }

    @Transactional
    fun unlikePost(postId: String, userId: String): PostLikeResponse {
        val isValidUserUUID = AppUtils.isUUIDValid(userId)
        if (!isValidUserUUID) {
            throw ConstraintViolationException("Invalid User UUID")
        }

        val isValidPostUUID = AppUtils.isUUIDValid(postId)
        if (!isValidPostUUID) {
            throw ConstraintViolationException("Invalid Post UUID")
        }

        val findLikePost = likePostRepository.findByPost_IdAndUser_Id(postId, userId)
            ?: throw ConstraintViolationException("User not liked this post")

        likePostRepository.delete(findLikePost)

        return PostLikeMapper.mapPostLikeToResponse(findLikePost, false)
    }
}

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
            SELECT pl.post.id as postId, COUNT(pl) AS count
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
    val postId: String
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