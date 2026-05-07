package com.back.domain.answer;

import com.back.domain.question.Question;
import com.back.domain.question.QuestionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/answer")
@Controller
@RequiredArgsConstructor
public class AnswerController {
    private final AnswerService answerService;
    private final QuestionService questionService;

    @PostMapping("/create/{question_id}")
    public String create(Model model,
                         @PathVariable("question_id")Integer id,
                         @Valid AnswerForm answerForm,
                         BindingResult bindingResult) {
        Question question = questionService.getQuestion(id);
        if(bindingResult.hasErrors())
        {
            model.addAttribute("question", question);
            return "question_detail";
        }
        answerService.write(question,answerForm.getContent());
        return String.format("redirect:/question/detail/%d",id);
    }
}
