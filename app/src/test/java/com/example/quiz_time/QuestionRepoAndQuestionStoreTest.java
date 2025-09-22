package com.example.quiz_time;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class QuestionRepoAndQuestionStoreTest {

    private final QuestionRepo repo = new QuestionRepo();

    @Test
    public void repo_getAll_isNotEmpty() {
        List<QuestionRepo.Question> all = repo.getAll();
        assertNotNull(all);
        assertTrue(all.size() > 0);
    }

    @Test
    public void repo_eachQuestion_hasTextAndCorrectAndThreeWrongs() {
        for (QuestionRepo.Question q : repo.getAll()) {
            assertNotNull(q.getQuestion());
            assertFalse(q.getQuestion().trim().isEmpty());

            assertNotNull(q.getCorrect());
            assertFalse(q.getCorrect().trim().isEmpty());

            assertNotNull(q.getWrong());
            assertEquals(3, q.getWrong().size());
        }
    }

    @Test
    public void repo_shuffleAll_sameSize_newList() {
        List<QuestionRepo.Question> original = repo.getAll();
        List<QuestionRepo.Question> shuffled = repo.shuffleAll();

        assertEquals(original.size(), shuffled.size());
        assertNotSame(original, shuffled);
    }
}
