package com.example.quiz_time;

import static com.example.quiz_time.QuestionStore.reset;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Question9 extends AppCompatActivity {

    private TextView total_score;
    private int score = 0;
    private int i;
    private int geo, geoCor, his, hisCor, art, artCor, nat, natCor;
    private int currentCategory;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_question9);

        total_score = findViewById(R.id.Score9);
        score = getIntent().getIntExtra("score", 0);
        total_score.setText(score + "/10");
        i = getIntent().getIntExtra("i",0);
        geo = getIntent().getIntExtra("geo", 0);
        geoCor = getIntent().getIntExtra("geoCor", 0);
        his = getIntent().getIntExtra("his", 0);
        hisCor = getIntent().getIntExtra("hisCor", 0);
        art = getIntent().getIntExtra("art", 0);
        artCor = getIntent().getIntExtra("artCor", 0);
        nat = getIntent().getIntExtra("nat", 0);
        natCor = getIntent().getIntExtra("natCor", 0);
        List<QuestionRepo.Question> questionSet = QuestionStore.get();

        QuestionRepo.Question current = questionSet.get(i);
        TextView qu1 = findViewById(R.id.Q9);
        Button bt1 = findViewById(R.id.b1of9);
        Button bt2 = findViewById(R.id.b2of9);
        Button bt3 = findViewById(R.id.b3of9);
        Button bt4 = findViewById(R.id.b4of9);

        qu1.setText("Question 9. " + current.getQuestion());
        if(current.GEO){
            geo += 1; currentCategory = 0;
        } else if (current.HIS){
            his += 1; currentCategory = 1;
        } else if (current.ART) {
            art += 1; currentCategory = 2;
        } else {
            nat += 1; currentCategory = 3;
        }

        List<String> answers = new ArrayList<>();
        answers.add(current.getCorrect());
        answers.addAll(current.getWrong());
        Collections.shuffle(answers);

        bt1.setText(answers.get(0));
        bt2.setText(answers.get(1));
        bt3.setText(answers.get(2));
        bt4.setText(answers.get(3));

        View.OnClickListener onAnswerClick = v ->{
            bt1.setEnabled(false); bt2.setEnabled(false); bt3.setEnabled(false); bt4.setEnabled(false);

            String chosen = ((Button) v).getText().toString();
            if(chosen.equals(current.getCorrect())){
                correct_answer(v);
            }else{
                wrong_answer(v);
            }
        };

        bt1.setOnClickListener(onAnswerClick);
        bt2.setOnClickListener(onAnswerClick);
        bt3.setOnClickListener(onAnswerClick);
        bt4.setOnClickListener(onAnswerClick);

    }

    public void correct_answer(View v){
        score++;
        total_score.setText(score + "/10");
        switch (currentCategory){
            case 0: geoCor += 1; break;
            case 1: hisCor += 1; break;
            case 2: artCor += 1; break;
            default: natCor += 1; break;
        }


        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {

            public void run() {
                Intent intent = new Intent(Question9.this, Question10.class);
                intent.putExtra("score", score);
                intent.putExtra("i", i + 1);
                intent.putExtra("geo", geo);
                intent.putExtra("geoCor", geoCor);
                intent.putExtra("his", his);
                intent.putExtra("hisCor", hisCor);
                intent.putExtra("art", art);
                intent.putExtra("artCor", artCor);
                intent.putExtra("nat", nat);
                intent.putExtra("natCor", natCor);
                startActivity(intent);
                finish();
            }
        }, 1500);
    }
    public void wrong_answer(View v) {

        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(Question9.this, Question10.class);
                intent.putExtra("score",score);
                intent.putExtra("i", i + 1);
                intent.putExtra("geo", geo);
                intent.putExtra("geoCor", geoCor);
                intent.putExtra("his", his);
                intent.putExtra("hisCor", hisCor);
                intent.putExtra("art", art);
                intent.putExtra("artCor", artCor);
                intent.putExtra("nat", nat);
                intent.putExtra("natCor", natCor);
                startActivity(intent);
                finish();
            }
        },1500);
    }



    public void home(View v){
        Intent i = new Intent(this, MainActivity.class);
        reset();
        startActivity(i);
    }



}