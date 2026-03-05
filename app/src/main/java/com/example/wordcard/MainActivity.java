package com.example.wordcard;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView wordText, scoreText, feedbackText;
    private EditText answerInput;
    private Button checkButton;

    // Список карточек со словами и переводами
    private List<WordCard> wordCards;
    private int currentIndex;
    private int score;
    private Random random;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация элементов интерфейса
        wordText = findViewById(R.id.wordText);
        scoreText = findViewById(R.id.scoreText);
        feedbackText = findViewById(R.id.feedbackText);
        answerInput = findViewById(R.id.answerInput);
        checkButton = findViewById(R.id.checkButton);

        // Инициализация данных
        initializeWordCards();
        random = new Random();
        score = 0;

        // Показ первого слова
        showNextWord();

        // Обработчик нажатия кнопки проверки
        checkButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkAnswer();
            }
        });
    }

    private void initializeWordCards() {
        wordCards = new ArrayList<>();
        wordCards.add(new WordCard("Hello", "Привет"));
        wordCards.add(new WordCard("Goodbye", "До свидания"));
        wordCards.add(new WordCard("Thank you", "Спасибо"));
        wordCards.add(new WordCard("Please", "Пожалуйста"));
        wordCards.add(new WordCard("Yes", "Да"));
        wordCards.add(new WordCard("No", "Нет"));
        wordCards.add(new WordCard("How are you?", "Как дела?"));
        wordCards.add(new WordCard("I'm fine", "У меня всё хорошо"));
        wordCards.add(new WordCard("Sorry", "Извините"));
        wordCards.add(new WordCard("Excuse me", "Простите"));
    }

    private void showNextWord() {
        // Случайный выбор слова
        currentIndex = random.nextInt(wordCards.size());
        WordCard currentCard = wordCards.get(currentIndex);
        wordText.setText(currentCard.getWord());
        answerInput.setText("");
        feedbackText.setText("");
    }

    private void checkAnswer() {
        String userAnswer = answerInput.getText().toString().trim();
        WordCard currentCard = wordCards.get(currentIndex);

        if (userAnswer.equalsIgnoreCase(currentCard.getTranslation())) {
            // Правильный ответ
            score++;
            scoreText.setText("Score: " + score);
            feedbackText.setText("Correct! ✅");
            feedbackText.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        } else {
            // Неправильный ответ
            feedbackText.setText("Incorrect! Correct answer: " + currentCard.getTranslation());
            feedbackText.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        }

        // Через 1 секунду показываем следующее слово
        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                showNextWord();
            }
        }, 1500);
    }

    // Класс для хранения карточки со словом и переводом
    private static class WordCard {
        private String word;
        private String translation;

        public WordCard(String word, String translation) {
            this.word = word;
            this.translation = translation;
        }

        public String getWord() {
            return word;
        }

        public String getTranslation() {
            return translation;
        }
    }
}
