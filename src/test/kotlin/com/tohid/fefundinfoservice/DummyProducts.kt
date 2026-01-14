package com.tohid.fefundinfoservice

import com.tohid.fefundinfoservice.controller.dtos.Derived
import com.tohid.fefundinfoservice.controller.dtos.Figures
import com.tohid.fefundinfoservice.controller.dtos.NameWrapper
import com.tohid.fefundinfoservice.controller.dtos.ProductIds
import com.tohid.fefundinfoservice.controller.dtos.RawProduct

fun dummyRawProduct(
    id: String = "QP00DE000CD5DET7",
    derived: Derived = dummyDerived(),
    ids: ProductIds = dummyIds(),
    figures: Figures = dummyFigures(),
) = RawProduct(
    _id = id,
    derived = derived,
    ids = ids,
    figures = figures,
)

fun dummyDerived(
    issuer: NameWrapper = NameWrapper("Issuer"),
    underlying: NameWrapper = NameWrapper("Underlying"),
) = Derived(
    issuer = issuer,
    underlying = underlying,
)

fun dummyIds(
    isin: String = "ISIN",
    wkn: String = "WKN",
) = ProductIds(
    isin = isin,
    wkn = wkn,
)

fun dummyFigures(
    sideYield: Double = 0.0,
    sideYieldPa: Double = 0.0,
) = Figures(
    sideYield = sideYield,
    sideYieldPa = sideYieldPa,
)
