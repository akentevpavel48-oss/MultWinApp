package com.example.multwinapp;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onClick1(View view){
        Intent intent = new Intent(this, MorningActivity.class);
        startActivity(intent);
    }

    public void onClick2(View view){
        Intent intent = new Intent(this, DayActivity.class);
        startActivity(intent);
    }

    public void onClick3(View view){
        Intent intent = new Intent(this, EveningActivity.class);
        startActivity(intent);
    }

    public void onClick4(View view){
        Intent intent = new Intent(this, NightActivity.class);
        startActivity(intent);
    }
}