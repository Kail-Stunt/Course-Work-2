package skypro.coursework2.service;

import skypro.coursework2.model.Question;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Collection;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class JavaQuestionServiceTest {

    private JavaQuestionService service;

    @BeforeEach
    void setUp() {
        service = new JavaQuestionService();
    }

    @Test
    void add_validQuestion_returnsQuestion() {
        Question question = service.add("Вопрос № 1", "Ответ на вопрос № 1");
        assertEquals("Вопрос № 1", question.getQuestionName());
        assertEquals("Ответ на вопрос № 1", question.getAnswer());
    }

    @Test
    void add_duplicate_question_notAddedTwice() {
        service.add("Вопрос № 1", "Ответ на вопрос № 1");
        service.add("Вопрос № 1", "Ответ на вопрос № 1");
        Collection<Question> all = service.getAll();
        assertEquals(1, all.size());
    }

    @Test
    void remove_existingQuestion_removesIt() {
        service.add("Вопрос № 1", "Ответ на вопрос № 1");
        service.remove("Вопрос № 1", "Ответ на вопрос № 1");
        assertTrue(service.getAll().isEmpty());
    }

    @Test
    void getAll_returnsAllQuestions() {
        service.add("Вопрос № 1", "Ответ на вопрос № 1");
        service.add("Вопрос № 2", "Ответ на вопрос № 2");
        Collection<Question> all = service.getAll();
        assertEquals(2, all.size());
    }

    @Test
    void getRandomQuestion_nonEmptyList_returnsNotNull() {
        service.add("Вопрос № 1", "Ответ на вопрос № 1");
        Question random = service.getRandomQuestion();
        assertNotNull(random);
    }
}