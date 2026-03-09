package com.example.viikko8;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText textInput;
    private TextView textOutput;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        textInput = findViewById(R.id.EuroInput);
        textOutput = findViewById(R.id.ResultText);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
    }

    public void convertDollar(View view) {
        double dollars = Double.parseDouble(String.valueOf(textInput.getText())) * 1.05;
        textOutput.setText(String.format("$%.2f", dollars));
    }

    public void convertPound(View view) {
        double pounds = Double.parseDouble(String.valueOf(textInput.getText())) * 0.83;
        textOutput.setText(String.format("£%.2f", pounds));

    }


}