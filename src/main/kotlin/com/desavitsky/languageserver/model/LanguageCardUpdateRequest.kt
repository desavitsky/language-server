package com.desavitsky.languageserver.model

import com.desavitsky.languageserver.entities.Language

data class LanguageCardUpdateRequest(
    val word: String,
    val translations: Map<Language, List<String>>,
    val comment: String?
)
