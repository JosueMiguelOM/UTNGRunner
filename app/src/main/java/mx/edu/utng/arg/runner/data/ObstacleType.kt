package mx.edu.utng.arg.runner.data

sealed class ObstacleType(
    val emoji: String,
    val name: String,
    val description: String
) {
    object JunkFood : ObstacleType(
        emoji = "🍔",
        name = "Comida Chatarra",
        description = "La mala alimentación afecta tu rendimiento académico"
    )

    object Alcohol : ObstacleType(
        emoji = "🍺",
        name = "Alcohol",
        description = "El alcohol daña tu cerebro y tu futuro"
    )

    object Drugs : ObstacleType(
        emoji = "\uD83D\uDEAC",
        name = "Drogas",
        description = "Las drogas destruyen tu vida y sueños"
    )

    companion object {
        fun random(): ObstacleType {
            return when ((0..2).random()) {
                0 -> JunkFood
                1 -> Alcohol
                else -> Drugs
            }
        }
    }
}