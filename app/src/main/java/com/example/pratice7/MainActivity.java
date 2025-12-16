package com.example.pratice7;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import android.view.View;
import android.widget.Button;
import android.content.Intent;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Делает приложение «edge‑to‑edge» (контент растягивается до краёв экрана)
        EdgeToEdge.enable(this);

        // Устанавливаем разметку один раз
        setContentView(R.layout.activity_register);

        // Применяем отступы, чтобы UI не перекрывался системными панелями
        View root = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Обработчик кнопки перехода к чату
        Button button = findViewById(R.id.btnRegistration);
        button.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MainPageActivity.class);
            startActivity(intent);
        });
    }

}