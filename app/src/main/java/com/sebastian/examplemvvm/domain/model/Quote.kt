package com.sebastian.examplemvvm.domain.model

import com.sebastian.examplemvvm.data.database.entities.QuoteEntity
import com.sebastian.examplemvvm.data.model.QuoteModel

data class Quote (val quote: String, val author: String)

fun QuoteModel.toDomain() = Quote(quote, author)
fun QuoteEntity.toDomain() = Quote(quote, author)


