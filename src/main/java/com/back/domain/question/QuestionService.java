package com.back.domain.question;

import com.back.domain.answer.Answer;
import com.back.domain.user.SiteUser;
import com.back.global.DataNotFoundException;
import jakarta.persistence.criteria.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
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
    private Specification<Question> search(String kw){
        return new Specification<Question>() {
            private static final long serialVersionUID = 1L;

            @Override
            public Predicate toPredicate(Root<Question> q, CriteriaQuery<?> query, CriteriaBuilder cb )  {
                query.distinct(true);
                Join<Question, SiteUser> u1 = q.join("author",  JoinType.INNER);
                Join<Question, Answer> a = q.join("answerList", JoinType.INNER);
                Join<Answer, SiteUser> u2 = a.join("author", JoinType.LEFT);
                return cb.or(cb.like(q.get("subject"),"%"+kw+"%"),
                        cb.like(q.get("content"),"%" + kw + "%"),
                        cb.like(u1.get("username"),"%"+kw+"%"),
                        cb.like(a.get("content"),"%"+kw+"%"),
                        cb.like(u2.get("username"),"%"+kw+"%"));
            }
        };
    }

    public Question getQuestion(long id){
        Optional<Question> opQ = this.findById(id);
        if(opQ.isEmpty())throw new DataNotFoundException("question not found");
        return opQ.get();
    }
    public Page<Question> getList(int page, String kw){
        List<Sort.Order> sorts = new ArrayList<>();
        sorts.add(Sort.Order.desc("createDate"));
        Pageable pageable = PageRequest.of(page,10, Sort.by(sorts));
        Specification<Question> spec = search(kw);
        return this.questionRepository.findAll(spec, pageable);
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
