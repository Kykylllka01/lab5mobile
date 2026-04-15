package com.example.lab5chat.ui.quiz

data class Question(
    val question: String,
    val answers: List<String>,
    val correctAnswerIndex: Int
)

class QuizViewModel {

    private val questions = listOf(
        Question(
            question = "Какой язык программирования используется для разработки Android приложений?",
            answers = listOf("Java", "Python", "C++", "JavaScript"),
            correctAnswerIndex = 0
        ),
        Question(
            question = "Что такое Activity в Android?",
            answers = listOf("База данных", "Компонент приложения", "Сервис", "Библиотека"),
            correctAnswerIndex = 1
        ),
        Question(
            question = "Какой компонент используется для хранения данных в Android?",
            answers = listOf("Intent", "BroadcastReceiver", "Room Database", "ContentProvider"),
            correctAnswerIndex = 2
        ),
        Question(
            question = "Что такое RecyclerView?",
            answers = listOf("Виджет для отображения списков", "База данных", "Сервис", "Фрагмент"),
            correctAnswerIndex = 0
        ),
        Question(
            question = "Какой формат используется для разметки в Android?",
            answers = listOf("HTML", "XML", "JSON", "YAML"),
            correctAnswerIndex = 1
        )
    )

    var currentQuestionIndex = 0
        private set

    var correctAnswers = 0
        private set

    val totalQuestions = questions.size

    var currentQuestion: Question? = null
        private set

    fun startQuiz() {
        currentQuestionIndex = 0
        correctAnswers = 0
        if (questions.isNotEmpty()) {
            currentQuestion = questions[currentQuestionIndex]
        }
    }

    fun hasCurrentQuestion(): Boolean {
        return currentQuestionIndex < questions.size
    }

    fun selectAnswer(answerIndex: Int) {
        currentQuestion?.let {
            if (answerIndex == it.correctAnswerIndex) {
                correctAnswers++
            }
        }
    }

    fun nextQuestion() {
        currentQuestionIndex++
        if (currentQuestionIndex < questions.size) {
            currentQuestion = questions[currentQuestionIndex]
        } else {
            currentQuestion = null
        }
    }
}
