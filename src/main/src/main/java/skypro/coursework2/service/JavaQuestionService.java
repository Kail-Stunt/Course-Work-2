package skypro.coursework2.service;

import skypro.coursework2.model.Question;
import org.springframework.stereotype.Service;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {

    private final Set<Question> questions = new LinkedHashSet<>();
    private Random rnd = new Random();
    @Override
    public Question add(String question, String answer) {
        if (question == null || answer == null || question.isBlank() || answer.isBlank()) {
            throw new IllegalArgumentException("Вопрос и ответ должны быть заполнены!");
        }
        questions.add(new Question(question, answer));
        return getLastAdded();
    }

    @Override
    public Question remove(String question, String answer) {
        Question q = new Question(question, answer);
        if (!questions.remove(q)) {
            throw new RuntimeException("Вопрос не найден!");
        }
        return q;
    }

    @Override
    public Collection<Question> getAll() {
        return new ArrayList<>(questions);
    }

    @Override
    public Question getRandomQuestion() {
        if (questions.isEmpty()) {
            throw new RuntimeException("Нет доступных вопросов.");
        }
        List<Question> list = new ArrayList<>(questions);
        return list.get(new Random().nextInt(list.size()));
    }

    private Question getLastAdded() {
        List<Question> list = new ArrayList<>(questions);
        return list.get(list.size() - 1);
    }

    // Для тестовых данных
    @EventListener(ContextRefreshedEvent.class)
    public void init() {
        add("Что такое JVM?", "Java Virtual Machine");
        add("Что такое JDK?", "Java Development Kit");
        add("Что такое JRE?", "Java Runtime Environment");
        add("Что такое класс?", "Заготовка для объектов");
        add("Что такое объект?", "Пример класса");
    }
}