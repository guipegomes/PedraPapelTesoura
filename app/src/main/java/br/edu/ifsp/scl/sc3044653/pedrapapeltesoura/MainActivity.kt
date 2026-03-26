package br.edu.ifsp.scl.sc3044653.pedrapapeltesoura

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<Button>(R.id.btn2Players).setOnClickListener {
            startGame(players = 2)
        }

        findViewById<Button>(R.id.btn3Players).setOnClickListener {
            startGame(players = 3)
        }
    }

    private fun startGame(players: Int) {
        val intent = Intent(this, GameActivity::class.java)
        intent.putExtra("players", players)
        startActivity(intent)
    }
}