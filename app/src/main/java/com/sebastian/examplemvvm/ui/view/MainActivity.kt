package com.sebastian.examplemvvm.ui.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sebastian.examplemvvm.data.model.QuoteModel
import com.sebastian.examplemvvm.domain.model.Quote
import com.sebastian.examplemvvm.ui.theme.ExampleMVVMTheme
import com.sebastian.examplemvvm.ui.viewmodel.QuoteViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val quoteViewModel : QuoteViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        quoteViewModel.onCreate()
        enableEdgeToEdge()
        setContent {
            ExampleMVVMTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ){ innerPadding ->
                    val quoteState by quoteViewModel.quoteModel.observeAsState()
                    val isLoading by quoteViewModel.isLoading.observeAsState(false)

                        Content(innerPadding, quoteState,isLoading)

                    // ProgressBar superpuesta
                    if (isLoading) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.3f)),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(28.dp),
                                color = Color.White,
                                strokeWidth = 3.dp
                            )
                        }
                }
            }
        }
    }
}



@Composable
private fun Content(innerPadding: PaddingValues, quoteState: Quote?, isLoading: Boolean) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Blue)
            .padding(16.dp)
            .clickable{
                if(!isLoading){
                    quoteViewModel.randomQuote()
                }
            },
        verticalArrangement = Arrangement.SpaceAround
    ) {
        // Este espacio empuja el contenido hacia los extremos
        // Texto en el centro
        Text(
            text = quoteState?.quote ?: "Proberbio desconocido",
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        // Texto abajo del todo con padding
        Text(
            text = quoteState?.author ?: "Autor desconocido",
            color = Color.White,
            fontSize = 16.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp), // Padding para que no toque el fondo
            textAlign = TextAlign.Center
        )
    }

   }
}




