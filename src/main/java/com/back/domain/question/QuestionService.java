package com.back.domain.question;

import com.back.domain.user.SiteUser;
import com.back.global.DataNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class QuestionService {
    private final QuestionRepository questionRepository;

    public Question write(String subject, String content, SiteUser user) {
        Question q1 = new Question(subject, content, user);
        this.questionRepository.save(q1);
        return q1;
    }
    public Question modify(Question q, String subject, String content) {
        q.setSubject(subject);
        q.setContent(content);
        q.setModifyDate(LocalDateTime.now());
        this.questionRepository.save(q);
        return q;
    }
    public void delete(Question q) {
        this.questionRepository.delete(q);
    }

    public void vote(Question q, SiteUser user){
        q.getVoter().add(user);
        this.questionRepository.save(q);
    }


    public Question getQuestion(long id){
        Optional<Question> opQ = this.findById(id);
        if(opQ.isEmpty())throw new DataNotFoundException("question not found");
        return opQ.get();
    }
    public Page<Question> getList(int page){
        List<Sort.Order> sorts = new ArrayList<>();
        sorts.add(Sort.Order.desc("createDate"));
        Pageable pageable = PageRequest.of(page,10, Sort.by(sorts));
        return this.questionRepository.findAll(pageable);
    }
    public List<Question> findAll() {
        return this.questionRepository.findAll();
    }
    public Optional<Question> findById(long id){
        return this.questionRepository.findById(id);
    }
    public Question findBySubject(String subject) {
        return this.questionRepository.findBySubject(subject);
    }
    public Question findBySubjectAndContent(String subject, String content) {
        return this.questionRepository.findBySubjectAndContent(subject,content);
    }
    public List<Question> findBySubjectLike(String subject) {
        return this.questionRepository.findBySubjectLike(subject);
    }
}
