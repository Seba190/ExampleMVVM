package com.sebastian.examplemvvm.domain

import com.sebastian.examplemvvm.data.QuoteRepository
import com.sebastian.examplemvvm.data.model.QuoteModel
import javax.inject.Inject

class GetQuotesUseCase @Inject constructor(private val repository: QuoteRepository) {

    suspend operator fun invoke(): List<QuoteModel>? = repository.getAllQuotes()
      //return  repository.getAllQuotes()

}