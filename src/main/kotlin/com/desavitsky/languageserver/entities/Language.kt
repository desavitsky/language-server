package com.desavitsky.languageserver.entities

@JvmInline
value class Language(val code: String) {
    override fun toString(): String = code
}