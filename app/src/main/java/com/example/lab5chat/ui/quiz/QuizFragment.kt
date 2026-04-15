package com.example.lab5chat.ui.quiz

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.lab5chat.databinding.FragmentQuizBinding

class QuizFragment : Fragment() {

    private var _binding: FragmentQuizBinding? = null
    private val binding get() = _binding!!

    private lateinit var quizViewModel: QuizViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentQuizBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        quizViewModel = QuizViewModel()

        showStartScreen()

        binding.startButton.setOnClickListener {
            startQuiz()
        }

        binding.continueButton.setOnClickListener {
            nextQuestion()
        }
    }

    private fun showStartScreen() {
        binding.startScreen.visibility = View.VISIBLE
        binding.quizScreen.visibility = View.GONE
        binding.resultScreen.visibility = View.GONE
    }

    private fun showQuizScreen() {
        binding.startScreen.visibility = View.GONE
        binding.quizScreen.visibility = View.VISIBLE
        binding.resultScreen.visibility = View.GONE
    }

    private fun showResultScreen() {
        binding.startScreen.visibility = View.GONE
        binding.quizScreen.visibility = View.GONE
        binding.resultScreen.visibility = View.VISIBLE

        val correctAnswers = quizViewModel.correctAnswers
        val totalQuestions = quizViewModel.totalQuestions
        binding.resultText.text = "Вы ответили правильно на $correctAnswers из $totalQuestions вопросов"
    }

    private fun startQuiz() {
        quizViewModel.startQuiz()
        showQuizScreen()
        updateQuestion()
    }

    private fun updateQuestion() {
        if (!quizViewModel.hasCurrentQuestion()) {
            showResultScreen()
            return
        }

        val currentQuestion = quizViewModel.currentQuestion!!
        binding.questionNumber.text = "Вопрос ${quizViewModel.currentQuestionIndex + 1} из ${quizViewModel.totalQuestions}"
        binding.questionText.text = currentQuestion.question
        binding.answer1.text = currentQuestion.answers[0]
        binding.answer2.text = currentQuestion.answers[1]
        binding.answer3.text = currentQuestion.answers[2]
        binding.answer4.text = currentQuestion.answers[3]

        binding.yourChoiceText.visibility = View.GONE
        binding.continueButton.isEnabled = false

        binding.answer1.setOnClickListener { selectAnswer(0) }
        binding.answer2.setOnClickListener { selectAnswer(1) }
        binding.answer3.setOnClickListener { selectAnswer(2) }
        binding.answer4.setOnClickListener { selectAnswer(3) }
    }

    private fun selectAnswer(answerIndex: Int) {
        quizViewModel.selectAnswer(answerIndex)
        binding.yourChoiceText.visibility = View.VISIBLE
        binding.yourChoiceText.text = "Ваш выбор: ${quizViewModel.currentQuestion!!.answers[answerIndex]}"
        binding.continueButton.isEnabled = true
    }

    private fun nextQuestion() {
        quizViewModel.nextQuestion()
        updateQuestion()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
