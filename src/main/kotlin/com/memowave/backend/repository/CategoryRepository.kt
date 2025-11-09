package com.memowave.backend.repository

import com.memowave.backend.entity.CategoryEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface CategoryRepository : JpaRepository<CategoryEntity, UUID> {
    fun findByName(name: String): CategoryEntity
}