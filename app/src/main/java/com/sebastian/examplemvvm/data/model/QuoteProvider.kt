package com.sebastian.examplemvvm.data.model

import javax.inject.Inject
import javax.inject.Singleton


//Esta clase debería ser eliminada porque ya no se necesita
@Singleton
class QuoteProvider @Inject constructor() {
        var quotes: List<QuoteModel> = emptyList()
}