package com.spring_boot.tutorial.student

import com.spring_boot.tutorial.entity.Student
import org.springframework.data.domain.Page

fun mapCreateStudentRequest(student: CreateStudentRequest): Student {
    return Student(firstName = student.firstName, lastName = student.lastName, age = student.age)
}

fun <T: Any> toPaginationModel(page: Page<T>): PaginationModel<T> {
    return PaginationModel(
        total = page.totalElements.toInt(),
        count = page.numberOfElements,
        hasMany = page.hasNext(),
        list = page.content
    )
}