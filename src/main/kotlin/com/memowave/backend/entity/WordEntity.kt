package com.memowave.backend.entity

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "Words")
data class WordEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,

    @Column()
    val word: String = "",

    @JsonProperty("category_id")
    @Column(name = "category_id")
    val categoryId: UUID? = null,

    @Column
    val transcription: String,

    @Column()
    val translation: String = "",

    @Column()
    val definition: String? = null,

    @JsonProperty("plural_form")
    @Column(name = "plural_form")
    val pluralForm: String,

    @Column
    val examples: List<String>,

    @JsonProperty("speech_part")
    @Column(name = "speech_part")
    val speechPart: String,

    @Column
    val formality: String,

    @JsonProperty("synonym_ids")
    @Column(name = "synonym_ids")
    val synonymIds: List<UUID>,

    @JsonProperty("antonym_ids")
    @Column(name = "antonym_ids")
    val antonymIds: List<UUID>,

    @JsonProperty("srs_quality")
    @Column(name = "srs_quality")
    val srsQuality: Double = 0.0,

    @JsonProperty("srs_repetition")
    @Column(name = "srs_repetition")
    val srsRepetition: Int = 0,

    @JsonProperty("srs_prev_ease_factor")
    @Column(name = "srs_rev_ease_factor")
    val srsPrevEaseFactor: Double = 2.5,

    @JsonProperty("srs_prev_interval")
    @Column(name = "srs_prev_interval")
    val srsPrevInterval: Int = 0,

    @JsonProperty("updated_at")
    @Column(name = "updated_at")
    val updatedAt: Long = System.currentTimeMillis(),

    @JsonProperty("created_at")
    @Column(name = "created_at")
    val createdAt: Long = System.currentTimeMillis()
)