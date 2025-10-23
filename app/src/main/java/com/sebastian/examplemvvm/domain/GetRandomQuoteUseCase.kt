package com.sebastian.examplemvvm.domain


import com.sebastian.examplemvvm.data.model.QuoteModel
import com.sebastian.examplemvvm.data.model.QuoteProvider

class GetRandomQuoteUseCase {
   // private val repository = QuoteRepository()
    operator fun invoke(): QuoteModel? {
        val quotes = QuoteProvider.quotes
        if(!quotes.isNullOrEmpty()){
            val randomNumber = (quotes.indices).random()
            return quotes[randomNumber]
        }
        return null
    }
}