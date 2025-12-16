package com.example.pratice7;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainPageActivity extends ComponentActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Делает приложение «edge‑to‑edge» (контент растягивается до краёв экрана)
        EdgeToEdge.enable(this);

        // Устанавливаем разметку один раз
        setContentView(R.layout.activity_main);

        // Применяем отступы, чтобы UI не перекрывался системными панелями
        View root = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        // Обработчик кнопки перехода к чату
        TextView button = findViewById(R.id.moreinfo);
        button.setOnClickListener(v -> {
            Intent intent = new Intent(MainPageActivity.this, ChatActivity.class);
            startActivity(intent);
        });
    }
}
