package com.back.domain.answer;

import com.back.domain.question.Question;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AnswerService {
    private final AnswerRepository answerRepository;

    public Answer write(Question q, String content) {
        Answer ans = new Answer(q,content);
        this.answerRepository.save(ans);
        return ans;
    }

    public Optional<Answer> findById(long id){
        return answerRepository.findById(id);
    }
}
