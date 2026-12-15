package com.spring_boot.tutorial.student

import com.spring_boot.tutorial.entity.Student
import org.springframework.data.jpa.repository.JpaRepository

interface StudentRepository: JpaRepository<Student, Int> {
}