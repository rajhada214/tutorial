package com.spring_boot.tutorial.social_media.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.Index
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.UpdateTimestamp
import org.hibernate.annotations.UuidGenerator
import java.time.LocalDateTime

@Entity
@Table(
    name = "post_message_tbl",
    indexes = [
        Index(
            name = "idx_post_message_created",
            columnList = "post_id, created_at, id"
        ),
        Index(
            name = "idx_post_message_parent",
            columnList = "parent_id"
        ),
        Index(
            name = "idx_post_message_user",
            columnList = "user_id"
        )
    ]
)
class PostMessage(
    @Id
    @UuidGenerator
    @Column(updatable = false, nullable = false)
    var id: String? = null,

    @Column(columnDefinition = "text", nullable = false)
    var message: String,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    var parent: PostMessage? = null,

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    var user: User? = null,

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "post_id", nullable = false)
    var post: Post? = null,

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    var createdAt: LocalDateTime? = null,

    @UpdateTimestamp
    @Column(name = "updated_at")
    var updatedAt: LocalDateTime? = null,

    @Column(name = "is_deleted", nullable = false)
    var isDeleted: Boolean? = false,
)