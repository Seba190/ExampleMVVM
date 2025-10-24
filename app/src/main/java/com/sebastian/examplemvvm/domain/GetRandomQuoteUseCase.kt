package com.sebastian.examplemvvm.domain


import com.sebastian.examplemvvm.data.QuoteRepository
import com.sebastian.examplemvvm.data.model.QuoteModel
import com.sebastian.examplemvvm.data.model.QuoteProvider
import com.sebastian.examplemvvm.domain.model.Quote
import javax.inject.Inject

class GetRandomQuoteUseCase @Inject constructor(private val repository: QuoteRepository){
   // private val repository = QuoteRepository()
  suspend operator fun invoke(): Quote? {
        val quotes = repository.getAllQuotesFromDatabase()
        if(!quotes.isNullOrEmpty()){
            val randomNumber = (quotes.indices).random()
            return quotes[randomNumber]
        }
        return null
    }
}