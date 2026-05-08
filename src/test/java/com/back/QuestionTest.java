package com.back;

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

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
@ActiveProfiles("test")
public class QuestionTest {
    @Autowired
    private QuestionService questionService;

    @Test
    @DisplayName("findAll")
    void findAllTest(){
        List<Question> all = questionService.findAll();
        assertFalse(all.isEmpty());

        Question q = all.getFirst();
        assertEquals("sbb가 무엇인가요?", q.getSubject());
    }
    @Test
    @DisplayName("findById")
    void findByIdTest(){
        Optional<Question> opQ = questionService.findById(1);
        assertFalse(opQ.isEmpty());
        assertEquals("sbb가 무엇인가요?",opQ.get().getSubject());
    }
    @Test
    @DisplayName("Test JPA")
    void testJpa(){
        Question q = questionService.findBySubjectAndContent(
                "sbb가 무엇인가요?", "sbb에 대해서 알고 싶습니다.");
        assertEquals(1, q.getId());
    }
    @Test
    @DisplayName("Test like query")
    void testLikeQuery(){
        List<Question> list = questionService.findBySubjectLike("sbb%");
        assertFalse(list.isEmpty());
        assertEquals("sbb가 무엇인가요?", list.getFirst().getSubject());
    }

    @Test
    @DisplayName("Test Modify Question")
    void testModify(){
        Optional<Question> oq = this.questionService.findById(1);
        assertTrue(oq.isPresent());
        Question q = oq.get();

        q.setSubject("수정된 제목");
        q = this.questionService.modify(q, "수정된 제목", q.getContent());

        oq = this.questionService.findById(q.getId());
        assertTrue(oq.isPresent());
        Question dbQ = oq.get();

        assertEquals(q.getId(), dbQ.getId());
        assertEquals(q.getSubject(), dbQ.getSubject());
    }


    @Test
    @DisplayName("Test Delete Question")
    void testDelQuestion(){
        Question q = this.questionService.write("delete subject", "delete content", user);
        long id = q.getId();

        Optional<Question> opFindQ = this.questionService.findById(id);
        assertTrue(opFindQ.isPresent());

        q = opFindQ.get();
        this.questionService.delete(q);

        opFindQ = this.questionService.findById(id);
        assertFalse(opFindQ.isPresent());
    }
}
