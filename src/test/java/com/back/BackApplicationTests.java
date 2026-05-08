package com.back;

import com.back.domain.answer.AnswerService;
import com.back.domain.question.Question;
import com.back.domain.question.QuestionService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BackApplicationTests {
    @Autowired
    private QuestionService questionService;
    @Autowired
    private AnswerService answerService;

    @Test
    @DisplayName("TestSet")
    void test(){
        for(long i=1;i<=300; i++){
            String subject = String.format("테스트 데이터입니다:[%03d]", i);
            String content = "내용무";
            Question question = this.questionService.write(subject, content);
            for(long j=1;j<=5; j++){
                content = String.format("테스트 응답입니다:[%03d]",j);
                this.answerService.write(question,content);
            }
        }
    }
}
