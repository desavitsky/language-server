package com.desavitsky.languageserver

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class LanguageserverApplication

fun main(args: Array<String>) {
	runApplication<LanguageserverApplication>(*args)
}
