package com.example.tictactio2

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var buttons: Array<Button>
    private lateinit var statusText: TextView
    private var currentPlayer = "X"
    private var board = Array(9) { "" }
    private var gameActive = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusText = findViewById(R.id.statusText)
        val resetButton = findViewById<Button>(R.id.resetButton)

        buttons = arrayOf(
            findViewById(R.id.button0),
            findViewById(R.id.button1),
            findViewById(R.id.button2),
            findViewById(R.id.button3),
            findViewById(R.id.button4),
            findViewById(R.id.button5),
            findViewById(R.id.button6),
            findViewById(R.id.button7),
            findViewById(R.id.button8)
        )

        for (i in buttons.indices) {
            buttons[i].setOnClickListener { onButtonClick(i) }
        }

        resetButton.setOnClickListener { resetGame() }
    }

    private fun onButtonClick(index: Int) {
        if (!gameActive || board[index].isNotEmpty()) return

        board[index] = currentPlayer
        buttons[index].text = currentPlayer

        if (checkWinner()) {
            statusText.text = "🎉 Player $currentPlayer Wins!"
            gameActive = false
        } else if (board.all { it.isNotEmpty() }) {
            statusText.text = "😐 It's a Draw!"
            gameActive = false
        } else {
            currentPlayer = if (currentPlayer == "X") "O" else "X"
            statusText.text = "Player $currentPlayer's Turn"
        }
    }

    private fun checkWinner(): Boolean {
        val winPositions = arrayOf(
            intArrayOf(0, 1, 2),
            intArrayOf(3, 4, 5),
            intArrayOf(6, 7, 8),
            intArrayOf(0, 3, 6),
            intArrayOf(1, 4, 7),
            intArrayOf(2, 5, 8),
            intArrayOf(0, 4, 8),
            intArrayOf(2, 4, 6)
        )

        for (pos in winPositions) {
            if (board[pos[0]] == currentPlayer &&
                board[pos[1]] == currentPlayer &&
                board[pos[2]] == currentPlayer
            ) {
                return true
            }
        }
        return false
    }

    private fun resetGame() {
        board = Array(9) { "" }
        currentPlayer = "X"
        gameActive = true
        statusText.text = "Player X's Turn"
        for (button in buttons) button.text = ""
    }
}
