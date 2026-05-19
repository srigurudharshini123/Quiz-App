package QuizApp;
import java.io.*;
import java.util.*;

// Question Class
class Question {
    String question;
    String[] options;
    char correctAnswer;

    Question(String question, String[] options, char correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    void display() {
        System.out.println("\n" + question);
        System.out.println("A. " + options[0]);
        System.out.println("B. " + options[1]);
        System.out.println("C. " + options[2]);
        System.out.println("D. " + options[3]);
    }

    boolean checkAnswer(char ans) {
        return Character.toUpperCase(ans) == correctAnswer;
    }
}

// Quiz Class using ARRAY
class Quiz {

    Question[] questions = new Question[100]; // fixed size
    int count = 0;
    int score = 0;

    // Load questions from file into array
    void loadQuestions() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("questions.txt"));
            String line;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split("\\|");

                String q = parts[0];
                String[] opts = {parts[1], parts[2], parts[3], parts[4]};
                char ans = parts[5].charAt(0);

                questions[count] = new Question(q, opts, ans);
                count++;
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error loading questions!");
        }
    }

    // Start quiz
    void startQuiz(String username) {
        Scanner input = new Scanner(System.in);

        for (int i = 0; i < count; i++) {
            questions[i].display();

            System.out.print("Your Answer: ");
            char ans = input.next().charAt(0);

            if (questions[i].checkAnswer(ans)) {
                score++;
            }
        }

        System.out.println("\nYour Score: " + score + "/" + count);

        String feedback;
        if (score == count) {
            feedback = "Excellent!";
        } else if (score >= count / 2) {
            feedback = "Good Job!";
        } else {
            feedback = "Needs Improvement!";
        }

        System.out.println("Feedback: " + feedback);

        updateUserFile(username, score, feedback);
    }

    // Update user file
    void updateUserFile(String username, int marks, String feedback) {
        try {
            File file = new File(username + ".txt");
            Scanner sc = new Scanner(file);

            String name = sc.nextLine();
            String age = sc.nextLine();
            String user = sc.nextLine();
            String pass = sc.nextLine();

            sc.close();

            FileWriter fw = new FileWriter(file);

            fw.write(name + "\n");
            fw.write(age + "\n");
            fw.write(user + "\n");
            fw.write(pass + "\n");
            fw.write(marks + "\n");
            fw.write(feedback + "\n");

            fw.close();

            System.out.println("Score saved successfully!");

        } catch (Exception e) {
            System.out.println("Error saving score!");
        }
    }
}

// Login System
class LoginSystem {

    static boolean login(String username, String password) {
        try {
            File file = new File(username + ".txt");

            if (!file.exists()) return false;

            Scanner sc = new Scanner(file);

            sc.nextLine(); // name
            sc.nextLine(); // age
            sc.nextLine(); // username
            String storedPass = sc.nextLine();

            sc.close();

            return storedPass.equals(password);

        } catch (Exception e) {
            return false;
        }
    }
}

// Main Class
public class Quiz_1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== ONLINE QUIZ SYSTEM =====");
        System.out.println("1. Login & Start Quiz");
        System.out.print("Enter choice: ");

        int choice = input.nextInt();
        input.nextLine();

        if (choice == 1) {

            System.out.print("Username: ");
            String username = input.nextLine();

            System.out.print("Password: ");
            String password = input.nextLine();

            if (LoginSystem.login(username, password)) {
                System.out.println("Login Successful!");

                Quiz quiz = new Quiz();
                quiz.loadQuestions();
                quiz.startQuiz(username);

            } else {
                System.out.println("Invalid Username or Password!");
            }
        }
    }
}





