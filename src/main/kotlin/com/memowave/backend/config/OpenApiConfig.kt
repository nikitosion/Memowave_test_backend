package com.memowave.backend.config

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Contact
import io.swagger.v3.oas.models.info.Info
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class OpenApiConfig {

    @Bean
    fun customOpenAPI(): OpenAPI {
        return OpenAPI()
            .info(
                Info()
                    .title("Memowave API")
                    .version("1.0.0")
                    .description("REST API для приложения запоминания иностранных слов")
                    /*.contact(
                        Contact()
                            .name("Memowave Support")
                            .url("https://memowave.com")
                    )*/
            )
    }
}