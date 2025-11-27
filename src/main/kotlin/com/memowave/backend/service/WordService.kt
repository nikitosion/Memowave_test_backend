package com.memowave.backend.service

import com.memowave.backend.entity.WordEntity
import com.memowave.backend.repository.WordRepository
import org.springframework.stereotype.Service
import java.util.UUID
import kotlin.jvm.optionals.getOrNull

@Service
class WordService(private val wordRepository: WordRepository) {
    fun getAllWords(): List<WordEntity> = wordRepository.findAll()

    fun getWordById(id: UUID): WordEntity? = wordRepository.findById(id).getOrNull()

    fun getWordsByCategoryId(categoryId: UUID): List<WordEntity> =
        wordRepository.findAll().filter { it.categoryId == categoryId }

    fun addWord(wordEntity: WordEntity): WordEntity = wordRepository.save(wordEntity)

    fun addWordsBatch(words: List<WordEntity>): List<WordEntity> = wordRepository.saveAll(words)

    fun deleteWord(id: UUID) = wordRepository.deleteById(id)

    fun updateWord(id: UUID, updatedWordEntity: WordEntity): WordEntity? {
        return wordRepository.findById(id).map { existing ->
            wordRepository.save(
                existing.copy(
                    word = updatedWordEntity.word,
                    categoryId = updatedWordEntity.categoryId,
                    translation = updatedWordEntity.translation,
                    definition = updatedWordEntity.definition,
                    transcription = updatedWordEntity.transcription,
                    pluralForm = updatedWordEntity.pluralForm,
                    examples = updatedWordEntity.examples,
                    speechPart = updatedWordEntity.speechPart,
                    formality = updatedWordEntity.formality,
                    synonymIds = updatedWordEntity.synonymIds,
                    antonymIds = updatedWordEntity.antonymIds,
                    srsQuality = updatedWordEntity.srsQuality,
                    srsRepetition = updatedWordEntity.srsRepetition,
                    srsPrevEaseFactor = updatedWordEntity.srsPrevEaseFactor,
                    srsPrevInterval = updatedWordEntity.srsPrevInterval,
                    updatedAt = updatedWordEntity.updatedAt
                )
            )
        }.getOrNull()
    }
}