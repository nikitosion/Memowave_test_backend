package com.memowave.backend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class MemowaveBackendApplication

fun main(args: Array<String>) {
	runApplication<MemowaveBackendApplication>(*args)
}
