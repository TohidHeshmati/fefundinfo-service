package com.tohid.fefundinfoservice.config

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import org.slf4j.LoggerFactory
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.core.env.Environment

@Configuration
class OpenApiConfig {
    @Bean
    fun customOpenAPI(): OpenAPI =
        OpenAPI().info(
            Info()
                .title("Financial Products API")
                .version("1.0")
                .description("API for processing and sorting financial products."),
        )

    @Bean
    fun logSwaggerUrl(env: Environment) =
        CommandLineRunner {
            val port = env.getProperty("server.port") ?: "8080"
            val swaggerPath = env.getProperty("springdoc.swagger-ui.path") ?: "/swagger-ui/index.html"

            // Construct the full URL. If path is "/", Swagger usually lives at /swagger-ui/index.html
            val url = "http://localhost:$port$swaggerPath"
            logger.info(
                """
                
                ##########################################################
                #
                #  🚀 '${env.getProperty("spring.application.name")?.uppercase()}' IS READY!
                #
                #  🌐 API Docs: $url
                #
                ##########################################################
                """.trimIndent(),
            )
        }

    private val logger = LoggerFactory.getLogger(javaClass)
}
