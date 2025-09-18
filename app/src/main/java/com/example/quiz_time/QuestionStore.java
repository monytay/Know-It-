package com.example.quiz_time;

import java.util.List;

public final class QuestionStore {
    private static List<QuestionRepo.Question> data;

    public static List<QuestionRepo.Question> get() {
        if(data == null) {
            data = new QuestionRepo().shuffleAll();
        }
        return data;
    }

    public static void reset(){
        data = null;
    }
}