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
            SiteUser user = userService.create("admin","adminmail@email.co", "admin_password");
            SiteUser siteUser = userService.create("test", "test@email.co","test_password");
            Question q1 = questionService.write("sbb가 무엇인가요?", "sbb에 대해서 알고 싶습니다.",siteUser);
            Question q2 = questionService.write("스프링부트 모델 질문입니다.", "id는 자동으로 생성되나요?",siteUser);  // 두번째 질문 저장

            Answer ans1 = answerService.write(q1, "sbb입니다.",user);
            Answer ans2 = answerService.write(q1, "스위스 연방 철도(Swiss Federal Railways)의 약자입니다.",user);
            Answer ans3 = answerService.write(q2, "네 자동으로 생성됩니다.",user);
            work2();
        }
    }
    void work2(){
        for(long i=1;i<=300; i++){
            SiteUser user = userService.create(String.format("test_question_user_%d",i),String.format("test_question_%d@mail.co",i),"test_question_password");
            String subject = String.format("테스트 데이터입니다:[%03d]", i);
            String content = "내용무";
            Question question;
            question = this.questionService.write(subject, content, user);
            for(long j=1;j<=5; j++){
                user = userService.create(String.format("test_answer_user_%d_%d",i,j),String.format("test_answer_%d_%d@mail.co",i,j),"test_answer_password");
                content = String.format("테스트 응답입니다:[%03d]",j);
                this.answerService.write(question,content, user);
            }
        }
    }
}
