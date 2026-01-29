package com.desavitsky.languageserver.entities

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import java.time.Instant
import java.util.UUID

@Document(collection = "language_cards")
data class LanguageCard(
    @Id
    val id: UUID,
    val mainLanguage: Language,
    val word: String,
    val translations: Map<Language, List<String>>,
    val cardType: CardType,
    val comment: String?,
    val createdDate: Instant,
    val modifiedDate: Instant
)
