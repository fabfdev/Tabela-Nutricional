package br.com.fabfdev.tabelanutricional.core.model

import java.util.UUID

data class WellnessNews(
    val id: UUID = UUID.randomUUID(),
    val title: String,
    val imageKey: String,
    val readTimeInMinutes: Int,
    val tags: List<WellnessNewsTag>
)