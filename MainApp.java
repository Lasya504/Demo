package onlineexam.main;

import java.util.Scanner;
import onlineexam.implementation.ExamPortal;
import onlineexam.exceptions.FailException;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExamPortal portal = new ExamPortal();

        portal.startExam();

        try {
            System.out.print("Enter your score (0 - 100): ");
            int score = sc.nextInt();
            portal.evaluateExam(score);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (FailException e) {
            System.out.println("Result: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        } finally {
            System.out.println("Thank you for attending the exam.");
        }

        sc.close();
    }
}
