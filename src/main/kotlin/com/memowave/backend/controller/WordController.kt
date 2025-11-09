package com.memowave.backend.controller

import com.memowave.backend.entity.WordEntity
import com.memowave.backend.service.WordService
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
class WordController(private val wordService: WordService) {

    @GetMapping
    fun getAllWords(): List<WordEntity> = wordService.getAllWords()
    
    @GetMapping("/{id}")
    fun getWordById(@PathVariable id: UUID): ResponseEntity<WordEntity> {
        val word = wordService.getWordById(id)
        return if (word != null) ResponseEntity.ok(word)
               else ResponseEntity.notFound().build()
    }
    
    @PostMapping
    fun createWord(@RequestBody word: WordEntity): ResponseEntity<WordEntity> {
        val savedWord = wordService.addWord(word)
        return ResponseEntity.ok(savedWord)
    }
    
    @PutMapping("/{id}")
    fun updateWord(@PathVariable id: UUID, @RequestBody updatedWord: WordEntity): ResponseEntity<WordEntity> {
        val word = wordService.updateWord(id, updatedWord)
        return if (word != null) ResponseEntity.ok(word) 
               else ResponseEntity.notFound().build()
    }
    
    @DeleteMapping("/{id}")
    fun deleteWord(@PathVariable id: UUID): ResponseEntity<Void> {
        wordService.deleteWord(id)
        return ResponseEntity.noContent().build()
    }
}