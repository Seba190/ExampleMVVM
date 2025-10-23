package com.sebastian.examplemvvm.data

import com.sebastian.examplemvvm.data.model.QuoteModel
import com.sebastian.examplemvvm.data.model.QuoteProvider
import com.sebastian.examplemvvm.data.network.QuoteService

class QuoteRepository {
    private val api = QuoteService()
    suspend fun getAllQuotes(): List<QuoteModel> {
        val response = api.getQuotes()
        QuoteProvider.quotes = response
        return response
    }
}