package com.example.quiz_time;

import static com.example.quiz_time.QuestionStore.reset;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Final extends AppCompatActivity {
    
    private TextView total_score;
    private int score;
    private int i;
    private TextView greet;
    private TextView comment;
    private int geo, geoCor, his, hisCor, art, artCor, nat, natCor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_final);
        
        total_score = findViewById(R.id.finalScore);
        score = getIntent().getIntExtra("score", 0);
        total_score.setText(score + "/10");
        geo = getIntent().getIntExtra("geo", 0);
        geoCor = getIntent().getIntExtra("geoCor", 0);
        his = getIntent().getIntExtra("his", 0);
        hisCor = getIntent().getIntExtra("hisCor", 0);
        art = getIntent().getIntExtra("art", 0);
        artCor = getIntent().getIntExtra("artCor", 0);
        nat = getIntent().getIntExtra("nat", 0);
        natCor = getIntent().getIntExtra("natCor", 0);
        
        greet = findViewById(R.id.greet);
        if(score >= 9){
            greet.setText("Excellent Result");
        } else if (score >= 7) {
            greet.setText("Good Result");
        } else if (score >= 4) {
            greet.setText("You could do better");
        } else {
            greet.setText("You suck!");
        }

        comment = findViewById(R.id.Comments);

        String feedback = "Here is some feedback for you!";

        if (geo>0) {
            if (geo == geoCor) {
                feedback += "\nGEOGRAPHY - You’ve got the whole world figured out!";
            } else if (geoCor == 0) {
                feedback += "\nGEOGRAPHY - Still lost at sea on this one!";
            } else if (geoCor+1 == geo) {
                feedback += "\nGEOGRAPHY - Almost mapped it all out — just one border slipped past you.";
            } else {
                feedback += "\nGEOGRAPHY - Your knowledge has some holes on the map — time to fill them in!";
            }
        }

        if (his>0) {
            if (his == hisCor) {
                feedback += "\nHISTORY - Historic! You clearly learned from the past and aced the present.";
            } else if (hisCor == 0) {
                feedback += "\nHISTORY - Those who forget history… clearly missed these questions hehe";
            } else if (hisCor+1 == his) {
                feedback += "\nHISTORY - Almost a full timeline — just one chapter missing.";
            } else {
                feedback += "\nHISTORY - Some lessons might need a quick review.";
            }
        }

        if (art>0) {
            if (art == artCor) {
                feedback += "\nART - A true masterpiece! Your art knowledge deserves to hang in the Louvre.";
            } else if (artCor == 0) {
                feedback += "\nART - Abstract failure — looks like modern art made no sense here!";
            } else if (artCor+1 == art) {
                feedback += "\nART - Nearly picture-perfect — just one brushstroke off.";
            } else {
                feedback += "\nART - Your palette of answers needs a little more color.";
            }
        }

        if (nat>0) {
            if (nat == natCor) {
                feedback += "\nNATURE - Naturally brilliant — you bloomed on every question!";
            } else if (natCor == 0) {
                feedback += "\nNATURE - The wild has won this round - time to grow some roots.";
            } else if (natCor+1 == nat) {
                feedback += "\nNATURE - Close to perfect — just one leaf out of place.";
            } else {
                feedback += "\nNATURE - Some branches of knowledge need watering.";
            }
        }

        comment.setText(feedback);
    }

    public void home(View v){
        Intent i = new Intent(this, MainActivity.class);
        reset();
        startActivity(i);
    }

    }