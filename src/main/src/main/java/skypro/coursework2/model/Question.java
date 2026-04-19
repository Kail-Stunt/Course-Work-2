package skypro.coursework2.model;

import java.util.Objects;

public class Question {
    private final String questionName;
    private final String answer;

    public Question(String question, String answer) {
        this.questionName = question;
        this.answer = answer;
    }

    public String getQuestionName() {
        return questionName;
    }

    public String getAnswer() {
        return answer;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Question question1 = (Question) o;
        return questionName.equals(question1.questionName) && answer.equals(question1.answer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(questionName, answer);
    }

    @Override
    public String toString() {
        return "Вопрос " + "вопрос ='" + questionName + '\'' + ", ответ ='" + answer + '\'';
    }
}