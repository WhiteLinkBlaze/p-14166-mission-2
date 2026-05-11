package com.back.domain.answer;

import com.back.domain.question.Question;
import com.back.domain.question.QuestionService;
import com.back.domain.user.SiteUser;
import com.back.domain.user.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;

@PreAuthorize("isAuthenticated()")
@RequestMapping("/answer")
@Controller
@RequiredArgsConstructor
public class AnswerController {
    private final AnswerService answerService;
    private final QuestionService questionService;
    private final UserService userService;
    @PostMapping("/create/{question_id}")
    public String create(Model model,
                         @PathVariable("question_id")Integer id,
                         @Valid AnswerForm answerForm,
                         BindingResult bindingResult,
                         Principal principal) {
        Question question = questionService.getQuestion(id);
        if(bindingResult.hasErrors())
        {
            model.addAttribute("question", question);
            return "question_detail";
        }
        SiteUser user = userService.getUser(principal.getName());
        Answer answer = answerService.write(question,answerForm.getContent(),user);
        return String.format("redirect:/question/detail/%d#answer_%d",id,answer.getId());
    }

    @GetMapping("/vote/{id}")
    public String vote(Principal principal, @PathVariable("id")Integer id){
        Answer answer = answerService.getAnswer(id);
        SiteUser user = userService.getUser(principal.getName());
        answerService.vote(answer, user);
        return String.format("redirect:/question/detail/%d#answer_%d",answer.getQuestion().getId(), answer.getId());
    }

    @GetMapping("/modify/{id}")
    public String modify(AnswerForm answerForm, Principal principal, @PathVariable("id") Integer id) {
        Answer answer = answerService.getAnswer(id);
        if(!answer.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정 권한이 없습니다.");
        }
        answerForm.setContent(answer.getContent());
        return "answer_form";
    }
    @PostMapping("/modify/{id}")
    public String modify(@Valid AnswerForm answerForm,BindingResult bindingResult, Principal principal, @PathVariable("id") Integer id) {
        if(bindingResult.hasErrors()){
            return "answer_form";
        }
        Answer answer = answerService.getAnswer(id);
        if(!answer.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "수정 권한이 없습니다.");
        }
        long questionId = answer.getQuestion().getId();
        answerService.modify(answer,answerForm.getContent());
        return String.format("redirect:/question/detail/%d#answer_%d", questionId, answer.getId());
    }
    @GetMapping("/delete/{id}")
    public String delete(Principal principal, @PathVariable("id") Integer id) {
        Answer ans = answerService.getAnswer(id);
        if(! ans.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"삭제 권한이 없습니다.");
        }
        long questionId = ans.getQuestion().getId();
        answerService.delete(ans);
        return String.format("redirect:/question/detail/%d",questionId);
    }
}
