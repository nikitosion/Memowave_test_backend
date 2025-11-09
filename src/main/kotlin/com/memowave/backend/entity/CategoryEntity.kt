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
@Table(name = "Categories")
data class CategoryEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,

    @Column()
    val name: String,

    @Column
    val name_translation: String,

    @Column
    val icon_url: String,

    @JsonProperty("updated_at")
    @Column(name = "updated_at")
    val updatedAt: Long,

    @JsonProperty("created_at")
    @Column(name = "created_at")
    val createdAt: Long = System.currentTimeMillis()
)
