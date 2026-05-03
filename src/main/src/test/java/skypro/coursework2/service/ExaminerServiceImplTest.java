package skypro.coursework2.service;

import skypro.coursework2.model.Question;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ExaminerServiceImplTest {

    @Mock
    private QuestionService questionService;

    private ExaminerServiceImpl examinerService;

    @BeforeEach
    void setUp() {
        examinerService = new ExaminerServiceImpl(questionService);
    }

    @Test
    void getQuestions_amountGreaterThanAvailable_throwsBadRequest() {
        when(questionService.getAll()).thenReturn(List.of(new Question("Q1", "A1")));

        assertThrows(ResponseStatusException.class, () -> {
            examinerService.getQuestions(2);
        });
    }

    @Test
    void getQuestions_validAmount_returnsCorrectSize() {
        List<Question> questions = List.of(
                new Question("Вопрос № 1", "Ответ на вопрос № 1"),
                new Question("Вопрос № 2", "Ответ на вопрос № 2"),
                new Question("Вопрос № 3", "Ответ на вопрос № 3")
        );
        when(questionService.getAll()).thenReturn(questions);

        var result = examinerService.getQuestions(2);
        assertEquals(2, result.size());
    }
}