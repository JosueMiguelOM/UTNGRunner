package mx.edu.utng.arg.runner.data

data class GameState(
    val playerY: Float = 0f,
    val playerVelocity: Float = 0f,
    val obstacles: List<Obstacle> = emptyList(),
    val score: Int = 0,
    val isGameOver: Boolean = false,
    val isJumping: Boolean = false,
    val gameSpeed: Float = 5f
) {
    companion object {
        const val MAX_JUMP_HEIGHT = 300f
        const val JUMP_VELOCITY = -22f
        const val GRAVITY = 0.9f
    }
}

data class Obstacle(
    val x: Float,
    val type: ObstacleType
) {
    companion object {
        const val WIDTH = 80f
        const val HEIGHT = 80f
    }
}