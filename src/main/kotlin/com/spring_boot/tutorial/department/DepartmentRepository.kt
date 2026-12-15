package com.spring_boot.tutorial.department

import com.spring_boot.tutorial.entity.Department
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface DepartmentRepository: JpaRepository<Department, Int> {

    @Query(
        "SELECT DISTINCT d FROM Department d left join fetch d.students",
    )
    fun getAllDepartmentsWithStudents() : List<Department>
}