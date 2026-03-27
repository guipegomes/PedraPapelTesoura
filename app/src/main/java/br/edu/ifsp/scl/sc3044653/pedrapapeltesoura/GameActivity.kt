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

    private val choices = listOf("Pedra", "Papel", "Tesoura")

    private fun beats(a: String, b: String): Boolean {
        return (a == "Pedra" && b == "Tesoura") ||
                (a == "Papel" && b == "Pedra") ||
                (a == "Tesoura" && b == "Papel")
    }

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

        if (players == 3) {
            tvBot2Choice.visibility = TextView.VISIBLE
        }

        findViewById<Button>(R.id.btnPedra).setOnClickListener { onPlayerChoice("Pedra") }
        findViewById<Button>(R.id.btnPapel).setOnClickListener { onPlayerChoice("Papel") }
        findViewById<Button>(R.id.btnTesoura).setOnClickListener { onPlayerChoice("Tesoura") }

        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }

        btnPlayAgain.setOnClickListener { resetGame() }
    }

    private fun onPlayerChoice(playerChoice: String) {
        val bot1Choice = choices.random()
        val bot2Choice = if (players == 3) choices.random() else null

        tvPlayerChoice.text = "Você: $playerChoice"
        tvBot1Choice.text = "Bot 1: $bot1Choice"
        if (players == 3) tvBot2Choice.text = "Bot 2: $bot2Choice"

        val result = if (players == 2) {
            calculate2Players(playerChoice, bot1Choice)
        } else {
            calculate3Players(playerChoice, bot1Choice, bot2Choice!!)
        }

        tvResult.text = result
        btnPlayAgain.visibility = Button.VISIBLE
    }

    private fun calculate2Players(player: String, bot1: String): String {
        return when {
            player == bot1 -> "🤝 Empate!"
            beats(player, bot1) -> "🏆 Você venceu!"
            else -> "💀 Você perdeu!"
        }
    }

    private fun calculate3Players(player: String, bot1: String, bot2: String): String {
        val allEqual = player == bot1 && bot1 == bot2
        val allDifferent = player != bot1 && bot1 != bot2 && player != bot2

        if (allEqual || allDifferent) return "🤝 Empate!"

        // Verifica se o jogador vence os dois bots
        if (beats(player, bot1) && beats(player, bot2)) return "🏆 Você venceu!"

        // Verifica se algum bot vence os outros dois
        if (beats(bot1, player) && beats(bot1, bot2)) return "💀 Você perdeu! Bot 1 venceu."
        if (beats(bot2, player) && beats(bot2, bot1)) return "💀 Você perdeu! Bot 2 venceu."

        return "🤝 Empate!"
    }

    private fun resetGame() {
        tvPlayerChoice.text = "Você: -"
        tvBot1Choice.text = "Bot 1: -"
        if (players == 3) tvBot2Choice.text = "Bot 2: -"
        tvResult.text = ""
        btnPlayAgain.visibility = Button.GONE
    }
}