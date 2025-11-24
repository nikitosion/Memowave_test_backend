package com.memowave.backend.controller

import com.memowave.backend.entity.CategoryEntity
import com.memowave.backend.entity.CategoryWithStats
import com.memowave.backend.service.CategoryService
import com.memowave.backend.service.WordService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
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
@Tag(name = "Category", description = "API для управления категориями")
class CategoryController(private val categoryService: CategoryService, private val wordService: WordService) {

    private fun calculateStats(category: CategoryEntity): CategoryWithStats {
        val wordsInCategory = wordService.getWordsByCategoryId(category.id!!)
        val learnedWordsCount = wordsInCategory.count { it.srsQuality >= 5 }
        // TODO: remake average accuracy calculation when accuracy field is added to WordEntity
        val avgAccuracy = if (wordsInCategory.isNotEmpty()) {
            (wordsInCategory.map { it.srsQuality }.average() / 5.0) * 100
        } else {
            0.0
        }

        return CategoryWithStats(
            categoryEntity = category,
            wordsCount = wordsInCategory.size,
            wordsLearned = learnedWordsCount,
            avgAccuracy = avgAccuracy
        )
    }

    @GetMapping
    @Operation(summary = "Получить все категории", description = "Возвращает список всех категорий из базы данных")
    @ApiResponse(responseCode = "200", description = "Успешно получены все слова")
    fun getAllWords(): List<CategoryWithStats>  {
        val categories = categoryService.getAllCategories()
        return categories.map { category ->
            calculateStats(category)
        }
    }


    @GetMapping("/{id}")
    @Operation(
        summary = "Получить категорию по ID",
        description = "Возвращает одну категорию по её уникальному идентификатору"
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Категория найдена"),
            ApiResponse(responseCode = "404", description = "Категория не найдена")
        ]
    )
    fun getWordById(
        @Parameter(description = "UUID категории", required = true)
        @PathVariable id: UUID
    ): ResponseEntity<CategoryWithStats> {
        val category = categoryService.getCategoryById(id)
        if (category != null) {
            val categoryWithStats = calculateStats(category)
            return ResponseEntity.ok(categoryWithStats)
        }
        else {
            return ResponseEntity.notFound().build()
        }
    }

    @PostMapping
    @Operation(summary = "Создать новую категорию", description = "Добавляет новую категорию в базу данных")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Категория успешно создана"),
            ApiResponse(responseCode = "400", description = "Некорректные данные")
        ]
    )
    fun createWord(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Данные новой категории",
            required = true,
            content = [Content(schema = Schema(implementation = CategoryEntity::class))]
        )
        @RequestBody category: CategoryEntity
    ): ResponseEntity<CategoryEntity> {
        val savedCategory = categoryService.addCategory(category)
        return ResponseEntity.ok(savedCategory)
    }

    @PostMapping("/batch")
    @Operation(summary = "Создать несколько категорий", description = "Добавляет несколько новых категорий в базу данных")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Категории успешно созданы"),
            ApiResponse(responseCode = "400", description = "Некорректные данные")
        ]
    )
    fun createCategoriesBatch(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Список новых категорий",
            required = true,
            content = [Content(schema = Schema(implementation = Array<CategoryEntity>::class))]
        )
        @RequestBody categories: List<CategoryEntity>
    ): ResponseEntity<List<CategoryEntity>> {
        val savedCategories = categoryService.addCategoriesBatch(categories)
        return ResponseEntity.ok(savedCategories)
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить категорию", description = "Обновляет существующую категорию по её ID")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Категория успешно обновлена"),
            ApiResponse(responseCode = "404", description = "Категория не найдена")
        ]
    )
    fun updateWord(
        @Parameter(description = "UUID категории", required = true)
        @PathVariable id: UUID,
        @RequestBody updatedCategory: CategoryEntity
    ): ResponseEntity<CategoryEntity> {
        val category = categoryService.updateCategory(id, updatedCategory)
        return if (category != null) ResponseEntity.ok(category)
        else ResponseEntity.notFound().build()
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить категорию", description = "Удаляет категорию по её ID")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "204", description = "Категория успешно удалена"),
            ApiResponse(responseCode = "404", description = "Категория не найдена")
        ]
    )
    fun deleteWord(
        @Parameter(description = "UUID категории", required = true)
        @PathVariable id: UUID
    ): ResponseEntity<Void> {
        categoryService.deleteCategory(id)
        return ResponseEntity.noContent().build()
    }
}