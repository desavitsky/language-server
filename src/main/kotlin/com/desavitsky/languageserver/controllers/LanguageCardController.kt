package com.desavitsky.languageserver.controllers

import com.desavitsky.languageserver.model.LanguageCardCreateRequest
import com.desavitsky.languageserver.model.LanguageCardDto
import com.desavitsky.languageserver.services.LanguageCardService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.time.Instant
import java.util.UUID

@RestController
class LanguageCardController(private val languageCardService: LanguageCardService) {


    @GetMapping("/cards/{cardId}")
    suspend fun getCardInfo(@PathVariable cardId: UUID): LanguageCardDto {
        val card = languageCardService.getCardInfo(cardId)
        return LanguageCardDto.fromLanguageCard(card!!)
    }


    @GetMapping("/cards?pageSize={pageSize}&pageNumber={pageNumber}")
    suspend fun getCards(@RequestParam pageSize: Int, @RequestParam pageNumber: Int?): List<LanguageCardDto> {
        val page = languageCardService.getNCards(pageSize, pageNumber ?: 0)

        // For simplicity, returning an empty list. Implement pagination as needed.
        return emptyList()
    }

    @PostMapping("/cards")
    suspend fun createNewCard(@RequestBody cardDto: LanguageCardCreateRequest): LanguageCardDto {
        val now = Instant.now()
        val id = UUID.randomUUID()
        val saved = languageCardService.addNewCard(cardDto.toLanguageCard(id, now))
        return LanguageCardDto.fromLanguageCard(saved)
    }

    @PatchMapping("/cards/{cardId}")
    suspend fun updateCard(
        @PathVariable cardId: UUID,
        @RequestBody updateRequest: Map<String, Any>
    ): Unit {
        val word = updateRequest["word"] as String?
        val translations = updateRequest["translations"] as Map<*, *>?
        val typedTranslations = translations?.mapKeys { it.key as com.desavitsky.languageserver.entities.Language }
            ?.mapValues { it.value as List<String> }
        languageCardService.updateCard(cardId, word, typedTranslations)
    }
}