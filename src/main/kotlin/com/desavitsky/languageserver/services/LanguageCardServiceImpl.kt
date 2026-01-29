package com.desavitsky.languageserver.services

import com.desavitsky.languageserver.entities.Language
import com.desavitsky.languageserver.entities.LanguageCard
import com.desavitsky.languageserver.repositories.LanguageCardsRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service
import java.util.UUID

// add errors for card not found etc
@Service
class LanguageCardServiceImpl(
    private val languageCardsRepository: LanguageCardsRepository
) : LanguageCardService {

    override suspend fun getCardInfo(cardId: UUID): LanguageCard? =
        languageCardsRepository.findById(cardId)


    // where to generate id?
    override suspend fun addNewCard(card: LanguageCard): LanguageCard {
        languageCardsRepository.save(card)
        return card
    }

    override suspend fun updateCard(
        cardId: UUID,
        word: String?,
        translations: Map<Language, List<String>>?
    ): Unit {
        when {
            word != null && translations != null -> {
                languageCardsRepository.updateWordAndTranslationsById(cardId, translations)
            }

            word != null -> {
                languageCardsRepository.updateWordById(cardId, word)
            }

            translations != null -> {
                languageCardsRepository.updateTranslationsById(cardId, translations)
            }
        }

    }

    override suspend fun deleteCard(cardId: UUID): Unit {
        languageCardsRepository.deleteById(cardId)
    }

    override suspend fun getNCards(pageSize: Int, pageNumber: Int): Page<LanguageCard> {
        return languageCardsRepository.findAll(PageRequest.of(pageNumber, pageSize))
    }
}