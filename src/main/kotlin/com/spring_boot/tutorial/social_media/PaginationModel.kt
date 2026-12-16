package com.spring_boot.tutorial.social_media

import org.springframework.data.domain.Page
import java.time.LocalDateTime

data class Cursor(
    val createdAt: LocalDateTime,
    val id: String
)

data class PaginationModel<T : Any>(
    var total: Int = 0,
    var count: Int = 0,
    var hasMany: Boolean = false,
    var list: List<T> = emptyList(),
    val nextCursor: Cursor? = null
)

fun <T : Any> toPaginationModel(
    page: Page<T>,
    cursorMapper: (T) -> Cursor
): PaginationModel<T> {
    val nextCursor = if (page.hasNext() && page.content.isNotEmpty()) {
        cursorMapper(page.content.last())
    } else {
        null
    }

    return PaginationModel(
        total = page.totalElements.toInt(),
        count = page.numberOfElements,
        hasMany = page.hasNext(),
        list = page.content,
        nextCursor = nextCursor
    )
}