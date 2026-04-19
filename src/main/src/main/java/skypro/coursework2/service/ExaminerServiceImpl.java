package skypro.coursework2.service;

import skypro.coursework2.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@org.springframework.stereotype.Service
public class ExaminerServiceImpl implements ExaminerService {

    private final QuestionService questionService;

    @Autowired
    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        Collection<Question> allQuestions = questionService.getAll();
        if (amount > allQuestions.size()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Запрошеное количество вопросов (" + amount +
                            ") превышает доступное кол-во вопросов (" + allQuestions.size() + ")"
            );
        }

        List<Question> shuffled = new ArrayList<>(allQuestions);
        Collections.shuffle(shuffled);

        return shuffled.subList(0, amount);
    }
}