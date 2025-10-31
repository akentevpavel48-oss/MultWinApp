package com.example.multwinapp;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DayActivity extends AppCompatActivity {
    private MyPushNotification myPushNotification;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_day);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        NotificationManager notificationManager = getSystemService(NotificationManager.class);
        myPushNotification = new MyPushNotification(this, notificationManager);

        Button btnNotify = findViewById(R.id.buttonNotify);
        btnNotify.setOnClickListener(view -> sendEndOfDayNotification());
    }

    private void sendEndOfDayNotification() {
        String title = "Скоро конец рабочего дня!";
        String message = "Не забудьте завершить ваши дела перед уходом.";
        myPushNotification.sendNotify(title, message);
    }

    public void onClick1(View view){
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }

    public void onClick2(View view){
        Intent intent = new Intent(this, EveningActivity.class);
        startActivity(intent);
    }
}