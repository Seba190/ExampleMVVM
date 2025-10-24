package com.sebastian.examplemvvm.domain

import com.sebastian.examplemvvm.data.QuoteRepository
import com.sebastian.examplemvvm.data.database.entities.toDatabase
import com.sebastian.examplemvvm.data.model.QuoteModel
import com.sebastian.examplemvvm.domain.model.Quote
import javax.inject.Inject

class GetQuotesUseCase @Inject constructor(private val repository: QuoteRepository) {

    suspend operator fun invoke(): List<Quote>?{
       val quotes = repository.getAllQuotesFromApi()

      return  if(quotes.isNotEmpty()){
            repository.clearQuotes()
            repository.insertQuotes(quotes.map { it.toDatabase() })
            quotes
        }else{
            repository.getAllQuotesFromDatabase()
        }
    }
      //return  repository.getAllQuotes()

}