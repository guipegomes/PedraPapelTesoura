package br.edu.ifsp.scl.sc3044653.pedrapapeltesoura

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class GameActivity : AppCompatActivity() {

    private var players = 2

    private lateinit var tvPlayerChoice: TextView
    private lateinit var tvBot1Choice: TextView
    private lateinit var tvBot2Choice: TextView
    private lateinit var tvResult: TextView
    private lateinit var btnPlayAgain: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        players = intent.getIntExtra("players", 2)

        tvPlayerChoice = findViewById(R.id.tvPlayerChoice)
        tvBot1Choice = findViewById(R.id.tvBot1Choice)
        tvBot2Choice = findViewById(R.id.tvBot2Choice)
        tvResult = findViewById(R.id.tvResult)
        btnPlayAgain = findViewById(R.id.btnPlayAgain)

        // Exibe tvBot2 apenas no modo 3 jogadores
        if (players == 3) {
            tvBot2Choice.visibility = TextView.VISIBLE
        }

        findViewById<Button>(R.id.btnPedra).setOnClickListener { onPlayerChoice("Pedra") }
        findViewById<Button>(R.id.btnPapel).setOnClickListener { onPlayerChoice("Papel") }
        findViewById<Button>(R.id.btnTesoura).setOnClickListener { onPlayerChoice("Tesoura") }

        btnPlayAgain.setOnClickListener { resetGame() }
    }

    private fun onPlayerChoice(choice: String) {
        // Lógica será implementada no próximo commit
        tvPlayerChoice.text = "Você: $choice"
        tvBot1Choice.text = "Bot 1: ?"
        if (players == 3) tvBot2Choice.text = "Bot 2: ?"
        tvResult.text = ""
        btnPlayAgain.visibility = Button.GONE
    }

    private fun resetGame() {
        tvPlayerChoice.text = "Você: -"
        tvBot1Choice.text = "Bot 1: -"
        if (players == 3) tvBot2Choice.text = "Bot 2: -"
        tvResult.text = ""
        btnPlayAgain.visibility = Button.GONE
    }
}