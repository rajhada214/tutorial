package com.spring_boot.tutorial.department

import com.spring_boot.tutorial.entity.Department
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/departments")
class DepartmentController {

    @Autowired
    lateinit var departmentService: DepartmentService

    @PostMapping
    fun createDepartment(@RequestBody dto: CreateDepartmentDto): Department {
        return departmentService.save(dto)
    }

    @GetMapping
    fun getDepartments(): List<Department> {
        return departmentService.findAll()
    }

    @GetMapping("/with_student")
    fun getDepartmentWithStudent(): Any {
        return departmentService.getDepartmentWithStudent()
    }
}