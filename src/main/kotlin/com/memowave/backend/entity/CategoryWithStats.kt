package com.memowave.backend.entity

import com.fasterxml.jackson.annotation.JsonProperty
import java.util.*

data class CategoryWithStats(
    val id: UUID? = null,
    val name: String,
    @JsonProperty("name_translation")
    val nameTranslation: String,
    @JsonProperty("icon_name")
    val iconName: String,
    @JsonProperty("words_count")
    val wordsCount: Int = 0,
    @JsonProperty("words_learned")
    val wordsLearned: Int = 0,
    @JsonProperty("avg_accuracy")
    val avgAccuracy: Double = 0.0,
    @JsonProperty("updated_at")
    val updatedAt: Long,
    @JsonProperty("created_at")
    val createdAt: Long = System.currentTimeMillis()
) {
    constructor(categoryEntity: CategoryEntity, wordsCount: Int, wordsLearned: Int, avgAccuracy: Double) : this(
        id = categoryEntity.id,
        name = categoryEntity.name,
        nameTranslation = categoryEntity.nameTranslation,
        iconName = categoryEntity.iconName,
        wordsCount = wordsCount,
        wordsLearned = wordsLearned,
        avgAccuracy = avgAccuracy,
        updatedAt = categoryEntity.updatedAt,
        createdAt = categoryEntity.createdAt
    )
}
