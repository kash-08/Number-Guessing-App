package com.company.numberguessingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.TextureView;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;

import java.util.ArrayList;
import java.util.Random;

public class GameActivity extends AppCompatActivity {

    private TextView tvTitle, tvResult, tvGuessCount, tvInc;
    private Button btnGuess;
    private EditText etGuess;
    Random r = new Random();
    int random;

    int remainingRight=10;
    ArrayList<Integer> guessesList= new ArrayList<>();
    int userAttempts=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        tvTitle = findViewById(R.id.tvTitle);
        tvResult = findViewById(R.id.tvResult);
        tvGuessCount = findViewById(R.id.tvGuessCount);
        tvInc = findViewById(R.id.tvInc);
        btnGuess = findViewById(R.id.btnGuess);
        etGuess = findViewById(R.id.etGuess);




        if (getIntent().getBooleanExtra("two", false)) {
            random = r.nextInt(90) + 10; // 10–99 (two digits)
        }
        else if (getIntent().getBooleanExtra("three", false)) {
            random = r.nextInt(900) + 100; // 100–999 (three digits)
        }
        else if (getIntent().getBooleanExtra("four", false)) {
            random = r.nextInt(9000) + 1000; // 1000–9999 (four digits)
        }

        btnGuess.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                String guess = etGuess.getText().toString();
                if(guess.equals("")){
                    Toast.makeText(GameActivity.this, "Please enter a guess", Toast.LENGTH_SHORT).show();
                }else{
                    tvTitle.setVisibility(View.VISIBLE);
                    tvResult.setVisibility(View.VISIBLE);
                    tvGuessCount.setVisibility(View.VISIBLE);
                    tvInc.setVisibility(View.VISIBLE);
                    userAttempts++;
                    remainingRight--;
                    int userGuess = Integer.parseInt(guess);
                    guessesList.add(userGuess);
                    tvResult.setText("Your Last guess is:"+guess);
                    tvGuessCount.setText("Your remaining right is:"+remainingRight);
                    if (userGuess == random) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(GameActivity.this);
                        builder.setTitle("Number Guessing Game");
                        builder.setCancelable(false);
                        builder.setMessage("Congratulations! My guess was"+random+"\n\n You know my number in "+userAttempts+" attempts \n\n Your guesses : "+guessesList+"\n\n Would you like to play again?");
                        builder.setPositiveButton("Yes", (dialogInterface, i) -> {
                            Intent intent = new Intent(GameActivity.this, MainActivity.class);
                            startActivity(intent);
                            finish();
                        });
                        builder.setNegativeButton("No", (dialogInterface, i) -> {
                            moveTaskToBack(true);
                            android.os.Process.killProcess(android.os.Process.myPid());
                            System.exit(1);
                        });
                        builder.create().show();
                    }
                    if(userGuess > random){
                        tvInc.setText("Decrease your guess");

                    }
                    if(userGuess < random){
                        tvInc.setText("Increase your guess");

                    }
                    if(remainingRight == 0){
                        AlertDialog.Builder builder = new AlertDialog.Builder(GameActivity.this);
                        builder.setTitle("Number Guessing Game");
                        builder.setCancelable(false);
                        builder.setMessage("Sorry! your right to guess is over"+"\n\n My guess was : "+random+" \n\n Your guesses : "+guessesList+"\n\n Would you like to play again?");
                        builder.setPositiveButton("Yes", (dialogInterface, i) -> {
                            Intent intent = new Intent(GameActivity.this, MainActivity.class);
                            startActivity(intent);
                            finish();
                        });
                        builder.setNegativeButton("No", (dialogInterface, i) -> {
                            moveTaskToBack(true);
                            android.os.Process.killProcess(android.os.Process.myPid());
                            System.exit(1);
                        });
                        builder.create().show();
                    }

                    etGuess.setText("");

                }

            }
        });
    }
}