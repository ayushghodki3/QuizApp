import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Task 8: Mini Project – Online Quiz App
 * Objective: Create a console-based quiz application using Java.
 * This class contains the logic to run the quiz, handle user input, and calculate the score.
 */
public class QuizApp {

    // ====================================================================
    // 1. QUESTION MODEL CLASS
    // ====================================================================

    /**
     * Represents a single quiz question, its options, and the correct answer.
     */
    private static class Question {
        private String text;
        private List<String> options;
        private int correctOptionIndex; // 0-indexed: 0 for option A, 1 for option B, etc.

        /**
         * Constructor for a Question.
         * @param text The question text.
         * @param options A list of possible answers.
         * @param correctOptionIndex The 0-based index of the correct answer in the options list.
         */
        public Question(String text, List<String> options, int correctOptionIndex) {
            this.text = text;
            this.options = options;
            this.correctOptionIndex = correctOptionIndex;
        }

        public String getText() {
            return text;
        }

        public List<String> getOptions() {
            return options;
        }

        public int getCorrectOptionIndex() {
            return correctOptionIndex;
        }
    }

    // ====================================================================
    // 2. QUIZ APPLICATION LOGIC
    // ====================================================================

    private static List<Question> initializeQuiz() {
        List<Question> questions = new ArrayList<>();

        // Question 1
        List<String> q1Options = List.of("A. Bytecode", "B. Source Code", "C. Object Code", "D. Machine Code");
        questions.add(new Question("Q1: What is the file extension for compiled Java classes?", q1Options, 0)); // A is correct

        // Question 2
        List<String> q2Options = List.of("A. System.out.print()", "B. console.log()", "C. cout <<", "D. printf()");
        questions.add(new Question("Q2: Which method is used to print output in Java?", q2Options, 0)); // A is correct

        // Question 3
        List<String> q3Options = List.of("A. int", "B. string", "C. boolean", "D. char");
        questions.add(new Question("Q3: Which of the following is NOT a primitive data type in Java?", q3Options, 1)); // B is correct

        // Question 4
        List<String> q4Options = List.of("A. new ClassName()", "B. ClassName.create()", "C. create ClassName", "D. ClassName object");
        questions.add(new Question("Q4: How do you instantiate (create an object of) a class in Java?", q4Options, 0)); // A is correct

        return questions;
    }

    // Helper function to map user input ('A', 'B', 'C', 'D') to index (0, 1, 2, 3)
    private static int getOptionIndex(String answer) {
        return switch (answer.toUpperCase()) {
            case "A" -> 0;
            case "B" -> 1;
            case "C" -> 2;
            case "D" -> 3;
            default -> -1; // Invalid input
        };
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Question> quizQuestions = initializeQuiz();
        int score = 0;
        int totalQuestions = quizQuestions.size();

        System.out.println("=========================================");
        System.out.println("  Welcome to the Java Knowledge Quiz!  ");
        System.out.println("=========================================");
        System.out.println("Answer by typing A, B, C, or D.");
        System.out.println("-----------------------------------------\n");

        // Main Quiz Loop
        for (int i = 0; i < totalQuestions; i++) {
            Question q = quizQuestions.get(i);

            // 1. Display Question
            System.out.println((i + 1) + ". " + q.getText());

            // 2. Display Options
            for (String option : q.getOptions()) {
                System.out.println("   " + option);
            }

            // 3. Get User Answer (Input loop for validation)
            String userAnswer = "";
            int userIndex = -1;
            boolean validAnswer = false;

            while (!validAnswer) {
                System.out.print("Your answer (A, B, C, D): ");
                if (scanner.hasNextLine()) {
                    userAnswer = scanner.nextLine().trim();
                    userIndex = getOptionIndex(userAnswer);

                    // Check if the input is one of the valid options and matches the number of available options
                    if (userIndex != -1 && userIndex < q.getOptions().size()) {
                        validAnswer = true;
                    } else {
                        System.out.println("Invalid input. Please enter A, B, C, or D.");
                    }
                } else {
                    // Handle case where input stream is closed
                    break;
                }
            }

            // 4. Score Answer
            if (userIndex == q.getCorrectOptionIndex()) {
                score++;
                System.out.println("  [Correct!]\n");
            } else {
                // Get the correct option letter for feedback
                char correctLetter = (char) ('A' + q.getCorrectOptionIndex());
                System.out.println("  [Incorrect. The correct answer was " + correctLetter + ".]\n");
            }
        }

        // ====================================================================
        // 3. DISPLAY RESULTS
        // ====================================================================

        System.out.println("\n=========================================");
        System.out.println("           QUIZ COMPLETED!             ");
        System.out.println("=========================================");
        System.out.println("Total Questions Attempted: " + totalQuestions);
        System.out.println("Your Final Score: " + score + " / " + totalQuestions);

        double percentage = (double) score / totalQuestions * 100;
        System.out.printf("Percentage: %.2f%%\n", percentage);

        scanner.close();
    }
}
