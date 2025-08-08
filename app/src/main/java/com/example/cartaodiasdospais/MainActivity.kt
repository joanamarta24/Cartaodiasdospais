package com.senai.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.R
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cartaodiasdospais.ui.theme.CartaodiasdospaisTheme

import org.w3c.dom.Text
import kotlin.io.path.Path

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CartaodiasdospaisTheme {
                Box{
                    Image(painter = painterResource(R.dra.)

                Column(
                    modifier = Modifier
                        .fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceAround
                ) {
                    Titulo("Titulo")
                    Mensagem("oii minha linda, como vc tá? eu n to bem")
                    Assinatura("Assinatura")
                }

            }

            }

        }
    }

}


@Composable
fun Titulo(titulo:String){
    Text("Titulo",
        fontSize= 60.sp,
        fontWeight = FontWeight.Bold
    )
}
@Composable
fun Mensagem(mensagem:String){
    Text("Mensagem",
        fontSize= 80.sp,
        lineHeight = 85.sp,
        letterSpacing = 2.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun Assinatura(assinatura:String){
    Text("Assinatura",
        textAlign = TextAlign.End,
        fontSize= 20.sp,

        )
}

