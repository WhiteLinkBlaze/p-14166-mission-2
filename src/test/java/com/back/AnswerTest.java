package com.back;


import com.back.domain.answer.Answer;
import com.back.domain.answer.AnswerService;
import com.back.domain.question.Question;
import com.back.domain.question.QuestionService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
public class AnswerTest {
    @Autowired
    private AnswerService answerService;
    @Autowired
    private QuestionService questionService;


    @Test
    @DisplayName("Test Find By ID Answer")
    void testFindById() {
        Optional<Answer> oa = this.answerService.findById(1);
        assertTrue(oa.isPresent());
        Answer a = oa.get();
        assertEquals(1, a.getQuestion().getId());
    }
    @Test
    @DisplayName("Test Find Answer: Question to Answer")
    void test(){
        Optional<Question> oq = this.questionService.findById(2);
        assertTrue(oq.isPresent());
        Question q = oq.get();

        List<Answer> answerList = q.getAnswerList();

        assertEquals(1, answerList.size());
        assertEquals("네 자동으로 생성됩니다.", answerList.getFirst().getContent());
    }
}
