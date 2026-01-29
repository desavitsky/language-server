package com.desavitsky.languageserver.model

import com.desavitsky.languageserver.entities.CardType
import com.desavitsky.languageserver.entities.Language
import com.desavitsky.languageserver.entities.LanguageCard
import java.time.Instant
import java.util.UUID

data class LanguageCardDto(
    val id: UUID,
    val mainLanguage: Language,
    val word: String,
    val translations: Map<Language, List<String>>, // move to domain model
    val cardType: CardType, // move to domain model
    val comment: String?
) {

    companion object {
        fun fromLanguageCard(languageCard: LanguageCard): LanguageCardDto = LanguageCardDto(
            id = languageCard.id,
            mainLanguage = languageCard.mainLanguage,
            word = languageCard.word,
            translations = languageCard.translations,
            cardType = languageCard.cardType,
            comment = languageCard.comment
        )
    }

    fun toLanguageCard(now: Instant): LanguageCard = LanguageCard(
        id = this.id,
        mainLanguage = this.mainLanguage,
        word = this.word,
        translations = this.translations,
        cardType = this.cardType,
        comment = null,
        createdDate = now,
        modifiedDate = now
    )
}
