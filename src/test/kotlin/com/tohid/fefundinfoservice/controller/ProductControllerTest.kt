package com.tohid.fefundinfoservice.controller

import com.tohid.fefundinfoservice.controller.dtos.ProductResponse
import com.tohid.fefundinfoservice.controller.dtos.RawProduct
import com.tohid.fefundinfoservice.dummyRawProduct
import com.tohid.fefundinfoservice.service.ProductService
import org.junit.jupiter.api.Test
import org.mockito.Mockito.`when`
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.http.MediaType
import org.springframework.test.context.bean.override.mockito.MockitoBean
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.content
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import tools.jackson.databind.ObjectMapper

@WebMvcTest(ProductController::class)
class ProductControllerTest {
    @Autowired
    private lateinit var mockMvc: MockMvc

    @MockitoBean
    private lateinit var productService: ProductService

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @Test
    fun `should return 200 and list of products when input is valid`() {
        val input = listOf(dummyRawProduct(id = "test-id"))
        val output = listOf(ProductResponse("Issuer", "test-id", "Stock", 5.0))

        val jsonBody = objectMapper.writeValueAsString(input)

        `when`(productService.processProducts(input)).thenReturn(output)

        mockMvc
            .perform(
                post("/api/v1/products/process")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(jsonBody),
            ).andExpect(status().isOk)
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$[0].id").value("test-id"))
            .andExpect(jsonPath("$[0].issuerName").value("Issuer"))
    }

    @Test
    fun `should return 400 when JSON is malformed`() {
        mockMvc
            .perform(
                post("/api/v1/products/process")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("{ \"invalid\": json }"), // Missing quotes, broken structure
            ).andExpect(status().isBadRequest)
    }

    @Test
    fun `should return empty list when input is empty`() {
        val input = emptyList<RawProduct>()
        `when`(productService.processProducts(input)).thenReturn(emptyList())

        mockMvc
            .perform(
                post("/api/v1/products/process")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("[]"),
            ).andExpect(status().isOk)
            .andExpect(content().string("[]"))
    }

    @Test
    fun `should return 500 when service throws an exception`() {
        val input = listOf(dummyRawProduct())
        `when`(productService.processProducts(input)).thenThrow(RuntimeException("Something went wrong"))

        mockMvc
            .perform(
                post("/api/v1/products/process")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(input)),
            ).andExpect(status().isInternalServerError)
    }
}
