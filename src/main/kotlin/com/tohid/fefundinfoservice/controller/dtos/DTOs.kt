package com.tohid.fefundinfoservice.controller.dtos
import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotBlank

data class RawProduct(
    @JsonProperty("_id")
    @field:NotBlank("Product ID cannot be blank")
    val _id: String,
    val derived: Derived,
    val ids: ProductIds,
    val figures: Figures,
)

fun RawProduct.toProductResponse() =
    ProductResponse(
        issuerName = derived.issuer.name,
        id = _id,
        underlyingStockName = derived.underlying.name,
        yield = figures.sideYieldPa,
    )

data class Derived(
    val issuer: NameWrapper,
    val underlying: NameWrapper,
)

data class NameWrapper(
    val name: String,
)

data class ProductIds(
    val isin: String,
    val wkn: String,
)

data class Figures(
    val sideYield: Double,
    val sideYieldPa: Double,
)

data class ProductResponse(
    val issuerName: String,
    val id: String,
    val underlyingStockName: String,
    val yield: Double,
)
