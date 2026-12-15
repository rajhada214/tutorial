package com.spring_boot.tutorial.social_media.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import org.hibernate.annotations.*
import java.time.LocalDateTime

@Entity
@Table(name = "post_tbl")
class Post(
    @Id
    @UuidGenerator
    @Column(nullable = false, updatable = false)
    var id: String? = null,

    var content: String? = null,

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    var createdAt: LocalDateTime? = null,

    @UpdateTimestamp
    @Column(name = "updated_at")
    var updatedAt: LocalDateTime? = null,

    @Column(name = "is_deleted", nullable = false)
    var isDeleted: Boolean? = false,

    @ManyToOne
    @JoinColumn(name = "user_id")
    var user: User? = null,
)