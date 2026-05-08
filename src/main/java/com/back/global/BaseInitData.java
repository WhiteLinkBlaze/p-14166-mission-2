package com.back.global;

import com.back.domain.answer.Answer;
import com.back.domain.answer.AnswerService;
import com.back.domain.question.Question;
import com.back.domain.question.QuestionService;
import com.back.domain.user.SiteUser;
import com.back.domain.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

@Configuration
@RequiredArgsConstructor
public class BaseInitData {
    @Autowired
    @Lazy
    private BaseInitData self;
    private final QuestionService questionService;
    private final AnswerService answerService;
    private final UserService userService;

    @Bean
    ApplicationRunner BaseInit() {
        return args -> {
            work1();
        };
    }

    void work1(){
        if(questionService.findAll().isEmpty()) {
            Question q1 = questionService.write("sbb가 무엇인가요?", "sbb에 대해서 알고 싶습니다.");
            Question q2 = questionService.write("스프링부트 모델 질문입니다.", "id는 자동으로 생성되나요?");  // 두번째 질문 저장

            Answer ans1 = answerService.write(q1, "sbb입니다.");
            Answer ans2 = answerService.write(q1, "스위스 연방 철도(Swiss Federal Railways)의 약자입니다.");
            Answer ans3 = answerService.write(q2, "네 자동으로 생성됩니다.");

            SiteUser user = userService.create("name","email@email.co", "password");
        }
    }
}
