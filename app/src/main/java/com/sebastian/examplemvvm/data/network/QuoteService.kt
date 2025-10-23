package com.sebastian.examplemvvm.data.network

import com.sebastian.examplemvvm.core.RetrofitHelper
import com.sebastian.examplemvvm.data.model.QuoteModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.Dispatcher
import javax.inject.Inject

class QuoteService @Inject constructor(private val api: QuoteApiClient) {
    suspend fun getQuotes(): List<QuoteModel> {
        return withContext(Dispatchers.IO) {
            val response = api.getAllQuotes()
            response.body() ?: emptyList()
        }
    }
}