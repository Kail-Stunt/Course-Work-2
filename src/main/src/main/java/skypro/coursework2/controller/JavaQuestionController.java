package skypro.coursework2.controller;

import skypro.coursework2.model.Question;
import skypro.coursework2.service.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {

    private final QuestionService javaQuestionService;

    public JavaQuestionController(QuestionService javaQuestionService) {
        this.javaQuestionService = javaQuestionService;
    }

    @GetMapping
    public Collection<Question> getAll() {
        return javaQuestionService.getAll();
    }

    @PostMapping("/add")
    public Question add(
            @RequestParam("question") String question,
            @RequestParam("answer") String answer
    ) {
        return javaQuestionService.add(question, answer);
    }

    @DeleteMapping("/remove")
    public Question remove(
            @RequestParam("question") String question,
            @RequestParam("answer") String answer
    ) {
        return javaQuestionService.remove(question, answer);
    }
}