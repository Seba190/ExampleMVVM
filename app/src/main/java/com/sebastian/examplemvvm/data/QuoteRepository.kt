package com.sebastian.examplemvvm.data

import com.sebastian.examplemvvm.data.database.dao.QuoteDao
import com.sebastian.examplemvvm.data.database.entities.QuoteEntity
import com.sebastian.examplemvvm.data.model.QuoteModel
import com.sebastian.examplemvvm.data.model.QuoteProvider
import com.sebastian.examplemvvm.data.network.QuoteService
import com.sebastian.examplemvvm.domain.model.Quote
import com.sebastian.examplemvvm.domain.model.toDomain
import javax.inject.Inject

class QuoteRepository @Inject constructor(
    private val api:QuoteService,
    private val quoteDao: QuoteDao){
    suspend fun getAllQuotesFromApi(): List<Quote> {
        val response = api.getQuotes()
        return response.map{ it.toDomain()}
    }
    suspend fun getAllQuotesFromDatabase():List<Quote> {
        val response = quoteDao.getAllQuotes()
        return response.map { it.toDomain() }
    }
    suspend fun insertQuotes(quotes:List<QuoteEntity>){
        quoteDao.insertAll(quotes)
    }
    suspend fun clearQuotes(){
        quoteDao.deleteAllQuotes()
    }

}