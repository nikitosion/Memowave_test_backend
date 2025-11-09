package com.memowave.backend.repository

import com.memowave.backend.entity.WordEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface WordRepository : JpaRepository<WordEntity, UUID> {
    fun findByWord(word: String?): WordEntity?
}