package com.desavitsky.languageserver.model

import com.desavitsky.languageserver.entities.CardType
import com.desavitsky.languageserver.entities.Language
import com.desavitsky.languageserver.entities.LanguageCard
import java.time.Instant
import java.util.UUID

data class LanguageCardCreateRequest(
    val mainLanguage: Language,
    val word: String,
    val translations: Map<Language, List<String>>, // move to domain model
    val cardType: CardType, // move to domain model
    val comment: String?
) {
    fun toLanguageCard(id: UUID, now: Instant): LanguageCard = LanguageCard(
        id = id,
        mainLanguage = this.mainLanguage,
        word = this.word,
        translations = this.translations,
        cardType = this.cardType,
        comment = this.comment,
        createdDate = now,
        modifiedDate = now
    )
}
