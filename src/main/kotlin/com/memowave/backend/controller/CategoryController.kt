package com.memowave.backend.controller

import com.memowave.backend.entity.CategoryEntity
import com.memowave.backend.service.CategoryService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/api/categories")
@CrossOrigin("*")
class CategoryController(private val categoryService: CategoryService) {

    @GetMapping
    fun getAllWords(): List<CategoryEntity> = categoryService.getAllCategories()
    
    @GetMapping("/{id}")
    fun getWordById(@PathVariable id: UUID): ResponseEntity<CategoryEntity> {
        val category = categoryService.getCategoryById(id)
        return if (category != null) ResponseEntity.ok(category)
               else ResponseEntity.notFound().build()
    }
    
    @PostMapping
    fun createWord(@RequestBody category: CategoryEntity): ResponseEntity<CategoryEntity> {
        val savedCategory = categoryService.addCategory(category)
        return ResponseEntity.ok(savedCategory)
    }
    
    @PutMapping("/{id}")
    fun updateWord(@PathVariable id: UUID, @RequestBody updatedCategory: CategoryEntity): ResponseEntity<CategoryEntity> {
        val category = categoryService.updateCategory(id, updatedCategory)
        return if (category != null) ResponseEntity.ok(category) 
               else ResponseEntity.notFound().build()
    }
    
    @DeleteMapping("/{id}")
    fun deleteWord(@PathVariable id: UUID): ResponseEntity<Void> {
        categoryService.deleteCategory(id)
        return ResponseEntity.noContent().build()
    }
}