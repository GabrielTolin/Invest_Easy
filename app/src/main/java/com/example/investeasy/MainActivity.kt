package com.example.investeasy

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale
import kotlin.math.pow

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Pegar os dados inseridos
        //Fazer as contas
        //Mostrar resultado

        //add função aos botões

        val symbols = DecimalFormatSymbols(Locale.getDefault()).apply{
            groupingSeparator = '.'
            decimalSeparator = ','
        }
        val df = DecimalFormat("#,##0.00", symbols)


        //Variaveis dos dados



        val resultadoInvest = findViewById<TextView>(R.id.tvResultadoInvestimento)
        val valorRendimento = findViewById<TextView>(R.id.tvValorRendimentos)
        val edtAporte = findViewById<EditText>(R.id.edtInserirValor)
        val edtMeses = findViewById<EditText>(R.id.edtMeses)
        val edtJuros = findViewById<EditText>(R.id.edtJuros)

        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val btnLimpar = findViewById<Button>(R.id.btnLimpar)

        //Calculos

        //VF = aporte * ((1 + juros)^meses - 1) / juros



        btnCalcular.setOnClickListener {

            //Validação

            if (edtAporte.text.isEmpty()){
                edtAporte.error = "Informe o aporte"
                edtAporte.requestFocus()
                return@setOnClickListener
            }

            if (edtMeses.text.isEmpty()){
                edtMeses.error = "Informe o número de meses"
                edtMeses.requestFocus()
                return@setOnClickListener
            }

            if (edtJuros.text.isEmpty()){
                edtJuros.error = "Informe a taxa de Juros"
                edtJuros.requestFocus()
                return@setOnClickListener
            }

            val aporte = edtAporte.text.toString().toDoubleOrNull() ?: 0.0
            val meses = edtMeses.text.toString().toDoubleOrNull()  ?: 0.0
            val juros = edtJuros.text.toString().toDoubleOrNull()  ?: 0.0

            //val valorFuturo = aporte * ((1 + i).pow(meses) - 1) / i
            val i = juros/100
            val valorFuturo = aporte * ((1 + i).pow(meses) -1)/ i
            val totalInvestido = aporte * meses
            val rendimento = valorFuturo - totalInvestido

            resultadoInvest.text = "€" + df.format(valorFuturo)
            valorRendimento.text = "€" + df.format(rendimento)


        }

        btnLimpar.setOnClickListener {

            edtJuros.text.clear()
            edtMeses.text.clear()
            edtAporte.text.clear()

            resultadoInvest.text = "€ 0.0"
            valorRendimento.text = "€ 0.0"





        }










    }
}