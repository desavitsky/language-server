package com.desavitsky.languageserver.repositories

import com.desavitsky.languageserver.entities.Language
import com.desavitsky.languageserver.entities.LanguageCard
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.mongodb.repository.Query
import org.springframework.data.mongodb.repository.Update
import org.springframework.data.repository.kotlin.*
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface LanguageCardsRepository : CoroutineCrudRepository<LanguageCard, UUID>, CoroutineSortingRepository<LanguageCard, UUID> {
    suspend fun findAll(pageable: Pageable): Page<LanguageCard>

    @Query("{ 'values.?0': ?1 }")
    suspend fun getByLanguage(language: String, value: String): LanguageCard?

    @Query("{ '_id': ?0 }")
    @Update($$"{ '$set': { 'word': ?1 } }")
    suspend fun updateWordById(id: UUID, word: String): LanguageCard?

    @Query("{ '_id': ?0 }")
    @Update($$"{ '$set': { 'translations': ?1 } }")
    suspend fun updateTranslationsById(id: UUID, translations: Map<Language, List<String>>): Long

    @Query("{ '_id': ?0 }")
    @Update($$"{ '$set': { 'word': ?1, 'translations': ?2 } }")
    suspend fun updateWordAndTranslationsById(id: UUID, translations: Map<Language, List<String>>): Long


}