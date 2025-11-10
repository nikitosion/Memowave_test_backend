package com.memowave.backend.service

import com.memowave.backend.entity.CategoryEntity
import com.memowave.backend.repository.CategoryRepository
import org.springframework.stereotype.Service
import java.util.UUID
import kotlin.jvm.optionals.getOrNull

@Service
class CategoryService(private val categoryRepository: CategoryRepository) {
    fun getAllCategories(): List<CategoryEntity> = categoryRepository.findAll()

    fun getCategoryById(id: UUID): CategoryEntity? = categoryRepository.findById(id).getOrNull()

    fun addCategory(categoryEntity: CategoryEntity): CategoryEntity = categoryRepository.save(categoryEntity)

    fun addCategoriesBatch(categories: List<CategoryEntity>): List<CategoryEntity> = categoryRepository.saveAll(categories)

    fun deleteCategory(id: UUID) = categoryRepository.deleteById(id)

    fun updateCategory(id: UUID, updatedCategoryEntity: CategoryEntity): CategoryEntity? {
        return categoryRepository.findById(id).map { exisiting ->
            categoryRepository.save(
                exisiting.copy(
                    name = updatedCategoryEntity.name,
                    name_translation = updatedCategoryEntity.name_translation,
                    icon_url = updatedCategoryEntity.icon_url,
                    updatedAt = System.currentTimeMillis()
                )
            )
        }.getOrNull()
    }
}