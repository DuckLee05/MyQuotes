package com.example.myquotes;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myquotes.ApiThread;

public class MainActivity extends AppCompatActivity {

    TextView textViewQuote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewQuote = findViewById(R.id.textViewQuote);

        ApiThread thread = new ApiThread(this);
        thread.start();
    }
}