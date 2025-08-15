package com.company.numberguessingapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    MaterialToolbar toolbar;
    private Button buttonStart;
    private RadioButton radioButton, radioButton2, radioButton3;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = findViewById(R.id.toolbar);
        buttonStart = findViewById(R.id.buttonStart);
        radioButton = findViewById(R.id.radioButton);
        radioButton2 = findViewById(R.id.radioButton2);
        radioButton3 = findViewById(R.id.radioButton3);

        buttonStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, GameActivity.class);
                if(!radioButton.isChecked() && !radioButton2.isChecked() && !radioButton3.isChecked()){
                    Snackbar.make(view, "Please select a number of digits", Snackbar.LENGTH_SHORT).show();

                }else{
                    if(radioButton3.isChecked()){
                        intent.putExtra("two", true);
                    }else if(radioButton2.isChecked()){
                        intent.putExtra("three", true);
                    }else if(radioButton.isChecked()){
                        intent.putExtra("four", true);
                    }
                    startActivity(intent);
                }

            }
        });

    }
}