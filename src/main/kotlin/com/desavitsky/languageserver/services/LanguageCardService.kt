package com.desavitsky.languageserver.services

import com.desavitsky.languageserver.entities.Language
import com.desavitsky.languageserver.entities.LanguageCard
import org.springframework.data.domain.Page
import java.util.UUID

interface LanguageCardService {
    suspend fun getCardInfo(cardId: UUID): LanguageCard?

    suspend fun addNewCard(card: LanguageCard): LanguageCard

    suspend fun updateCard(cardId: UUID, word: String?, translations: Map<Language, List<String>>?): Unit

    suspend fun deleteCard(cardId: UUID): Unit

    suspend fun getNCards(pageSize: Int, pageNumber: Int): Page<LanguageCard>

}