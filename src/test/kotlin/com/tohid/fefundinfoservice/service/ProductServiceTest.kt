package com.tohid.fefundinfoservice.service

import com.tohid.fefundinfoservice.dummyFigures
import com.tohid.fefundinfoservice.dummyRawProduct
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ProductServiceTest {
    private val productService = ProductService()

    @Test
    fun `should sort products by yield descending and map correctly`() {
        val lowP = dummyRawProduct(id = "low", figures = dummyFigures(sideYieldPa = 2.0))
        val midP = dummyRawProduct(id = "mid", figures = dummyFigures(sideYieldPa = 4.0))
        val highP = dummyRawProduct(id = "high", figures = dummyFigures(sideYieldPa = 6.0))
        val input = listOf(lowP, highP, midP)

        val result = productService.processProducts(input)
        val expectedOrder = listOf("high", "mid", "low")
        val actualOrder = result.map { it.id }

        assertEquals(expectedOrder, actualOrder)
        val topProduct = result[0]
        assertEquals(highP.derived.issuer.name, topProduct.issuerName)
        assertEquals(highP.figures.sideYieldPa, topProduct.yield)
    }

    @Test
    fun `should return empty list when input is empty`() {
        val result = productService.processProducts(emptyList())
        assertEquals(0, result.size)
    }

    @Test
    fun `should handle products with identical yields`() {
        val p1 = dummyRawProduct(id = "A", figures = dummyFigures(sideYieldPa = 5.0))
        val p2 = dummyRawProduct(id = "B", figures = dummyFigures(sideYieldPa = 5.0))

        val result = productService.processProducts(listOf(p1, p2))
        assertEquals(2, result.size)
    }

    @Test
    fun `should correctly sort negative and zero yields`() {
        val neg = dummyRawProduct(id = "neg", figures = dummyFigures(sideYieldPa = -1.0))
        val zero = dummyRawProduct(id = "zero", figures = dummyFigures(sideYieldPa = 0.0))
        val pos = dummyRawProduct(id = "pos", figures = dummyFigures(sideYieldPa = 1.0))

        val result = productService.processProducts(listOf(neg, pos, zero))
        assertEquals(listOf("pos", "zero", "neg"), result.map { it.id })
    }
}
