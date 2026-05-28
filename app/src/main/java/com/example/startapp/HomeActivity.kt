package com.example.startapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

private lateinit var onClickListener: () -> Unit
private val HomeActivity.btnVagasOcupadas: Any
    get() {
        TODO()
    }

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.btnSaida)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val intent = Intent(this, VagasOcupadasActivity::class.java)
        val btnVagasOcupadas = findViewById<Button>(R.id.btnVagasOcupadas)
        btnVagasOcupadas.setOnClickListener {
            startActivity(intent)
        }
        val intent2 = Intent(this, VagasLivresActivity::class.java)
        val btnVagasLivres = findViewById<Button>(R.id.btnVagasLivres)
        btnVagasLivres.setOnClickListener {
            startActivity(intent2)
        }
        val intent3 = Intent(this, EntradaActivity::class.java)
        val btnEntrada = findViewById<Button>(R.id.btnEntrada)
        btnEntrada.setOnClickListener {
            startActivity(intent3)
        }
        val intent4 = Intent(this, SaidaActivity::class.java)
        val btnSaida2 = findViewById<Button>(R.id.btnSaida2)
        btnSaida2.setOnClickListener {
            startActivity(intent4)
        }
        val intent5 = Intent(this, HistoricoActivity::class.java)
        val btnHistorico = findViewById<Button>(R.id.btnHistorico)
        btnHistorico.setOnClickListener {
            startActivity(intent5)
        }


        fun findViewById(id: Any) {}
    }
}