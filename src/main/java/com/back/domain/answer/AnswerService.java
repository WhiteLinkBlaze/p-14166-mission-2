package com.back.domain.answer;

import com.back.domain.question.Question;
import com.back.domain.user.SiteUser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AnswerService {
    private final AnswerRepository answerRepository;

    public Answer write(Question q, String content, SiteUser siteUser) {
        Answer ans = new Answer(q,content,siteUser);
        this.answerRepository.save(ans);
        return ans;
    }
    public Answer modify(Answer ans, String content, SiteUser siteUser) {
        ans.setContent(content);
        ans.setModifyDate(LocalDateTime.now());
        this.answerRepository.save(ans);
        return ans;
    }
    public Optional<Answer> findById(long id){
        return answerRepository.findById(id);
    }
}
