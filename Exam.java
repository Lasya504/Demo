package onlineexam.interfaces;

public interface Exam {
    void startExam();
    void evaluateExam(int score) throws Exception;
}
