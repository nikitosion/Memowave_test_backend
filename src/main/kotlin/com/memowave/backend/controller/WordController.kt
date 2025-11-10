package com.memowave.backend.controller

import com.memowave.backend.entity.WordEntity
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
@RequestMapping("/api/words")
@CrossOrigin("*")
@Tag(name = "Words", description = "API для управления словами")
class WordController(private val wordService: WordService) {

    @GetMapping
    @Operation(summary = "Получить все слова", description = "Возвращает список всех слов из базы данных")
    @ApiResponse(responseCode = "200", description = "Успешно получены все слова")
    fun getAllWords(): List<WordEntity> = wordService.getAllWords()

    @GetMapping("/{id}")
    @Operation(
        summary = "Получить слово по ID",
        description = "Возвращает одно слово по его уникальному идентификатору"
    )
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Слово найдено"),
            ApiResponse(responseCode = "404", description = "Слово не найдено")
        ]
    )
    fun getWordById(
        @Parameter(description = "UUID слова", required = true)
        @PathVariable id: UUID
    ): ResponseEntity<WordEntity> {
        val word = wordService.getWordById(id)
        return if (word != null) ResponseEntity.ok(word)
        else ResponseEntity.notFound().build()
    }

    @PostMapping
    @Operation(summary = "Создать новое слово", description = "Добавляет новое слово в базу данных")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Слово успешно создано"),
            ApiResponse(responseCode = "400", description = "Некорректные данные")
        ]
    )
    fun createWord(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Данные нового слова",
            required = true,
            content = [Content(schema = Schema(implementation = WordEntity::class))]
        )
        @RequestBody word: WordEntity
    ): ResponseEntity<WordEntity> {
        val savedWord = wordService.addWord(word)
        return ResponseEntity.ok(savedWord)
    }

    @PostMapping("/batch")
    @Operation(summary = "Создать несколько слов", description = "Добавляет несколько новых слов в базу данных")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Слова успешно созданы"),
            ApiResponse(responseCode = "400", description = "Некорректные данные")
        ]
    )
    fun createWordsBatch(
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Список новых слов",
            required = true,
            content = [Content(schema = Schema(implementation = Array<WordEntity>::class))]
        )
        @RequestBody words: List<WordEntity>
    ): ResponseEntity<List<WordEntity>> {
        val savedWords = wordService.addWordsBatch(words)
        return ResponseEntity.ok(savedWords)
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить слово", description = "Обновляет существующее слово по его ID")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Слово успешно обновлено"),
            ApiResponse(responseCode = "404", description = "Слово не найдено")
        ]
    )
    fun updateWord(
        @Parameter(description = "UUID слова", required = true)
        @PathVariable id: UUID,
        @RequestBody updatedWord: WordEntity
    ): ResponseEntity<WordEntity> {
        val word = wordService.updateWord(id, updatedWord)
        return if (word != null) ResponseEntity.ok(word)
        else ResponseEntity.notFound().build()
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить слово", description = "Удаляет слово по его ID")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "204", description = "Слово успешно удалено"),
            ApiResponse(responseCode = "404", description = "Слово не найдено")
        ]
    )
    fun deleteWord(
        @Parameter(description = "UUID слова", required = true)
        @PathVariable id: UUID
    ): ResponseEntity<Void> {
        wordService.deleteWord(id)
        return ResponseEntity.noContent().build()
    }
}