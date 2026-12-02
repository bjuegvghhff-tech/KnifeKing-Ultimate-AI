package com.knifeking.ultimateai

enum class GamePhase {
    WAITING,
    PLAYING,
    SUCCESS,
    FAILED,
    UNKNOWN
}

data class GameState(
    val phase: GamePhase,
    val confidence: Float,
    val message: String
)

class GameStateAnalyzer {

    fun analyze(
        successDetected: Boolean,
        failureDetected: Boolean,
        targetDetected: Boolean,
        timerVisible: Boolean
    ): GameState {

        if (successDetected) {
            return GameState(
                GamePhase.SUCCESS,
                0.95f,
                "Fase concluída"
            )
        }

        if (failureDetected) {
            return GameState(
                GamePhase.FAILED,
                0.95f,
                "Fase perdida"
            )
        }

        if (targetDetected && timerVisible) {
            return GameState(
                GamePhase.PLAYING,
                0.80f,
                "Partida em andamento"
            )
        }

        if (!targetDetected && !timerVisible) {
            return GameState(
                GamePhase.WAITING,
                0.60f,
                "Aguardando início da fase"
            )
        }

        return GameState(
            GamePhase.UNKNOWN,
            0.30f,
            "Estado não identificado"
        )
    }
}
