package mx.edu.utng.arg.runner.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mx.edu.utng.arg.runner.data.GameState
import mx.edu.utng.arg.runner.domain.GameEngine

class GameViewModel : ViewModel() {
    private val _gameState = MutableStateFlow(GameState())
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    private val frameDelayMillis = 16L
    private var isGameLoopRunning = false

    fun startGame() {
        _gameState.value = GameEngine.resetGame()
        if (isGameLoopRunning) return

        isGameLoopRunning = true
        viewModelScope.launch {
            while (isGameLoopRunning && !_gameState.value.isGameOver) {
                _gameState.value = GameEngine.updateGameState(_gameState.value)
                delay(frameDelayMillis)
            }
            isGameLoopRunning = false
        }
    }

    fun onJump() {
        _gameState.value = GameEngine.jump(_gameState.value)
    }

    fun restartGame() {
        startGame()
    }

    override fun onCleared() {
        super.onCleared()
        isGameLoopRunning = false
    }
}