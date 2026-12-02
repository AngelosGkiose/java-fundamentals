import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] questions = {
                "Which data structure follows the Last In, First Out (LIFO) principle?",
                "What is the average time complexity of binary search on a sorted array?",
                "Which SQL clause is used to filter groups after aggregation?",
                "Which HTTP status code indicates that a resource has been successfully created?",
                "Which OOP principle involves hiding internal implementation details and restricting direct access to data?"
        };

        String[][] options = {
                {"1.Queue", "2.Stack", "3.Linked List", "4.Hash Table"},
                {"1.O(n)", "2.O(n^2)", "3.O(log n)", "4.O(1)"},
                {"1.WHERE", "2.ORDER BY", "3.GROUP BY", "4.HAVING"},
                {"1.200", "2.201", "3.204", "4.301"},
                {"1.Encapsulation", "2.Inheritance", "3.Polymorphism", "4.Composition"}
        };

        int[] answers = {2, 3, 4, 2, 1};
        boolean playAgain = true;
        displayWelcome();
        while (playAgain) {
            int score = 0;
            for (int i = 0; i < questions.length; i++) {
                int guess;
                boolean isCorrect;
                displayQuestion(questions[i], options[i]);
                guess = getGuess(scanner, options[i].length);
                isCorrect = checkAnswer(guess, answers[i], options[i][answers[i] - 1]);
                if (isCorrect) {
                    score++;
                }
            }
            displayScore(score, questions.length);
            playAgain = askPlayAgain(scanner);
        }
        scanner.close();
    }


    static void displayWelcome() {
        System.out.println("Welcome to the Computer Science Quiz!");
    }

    static void displayQuestion(String question, String[] options) {
        System.out.println(question);
        for (String option : options) {
            System.out.println(option);
        }
    }

    static int getGuess(Scanner scanner, int maxOptions) {
        while (true) {
            System.out.printf("Enter your guess (1-%d): ", maxOptions);
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                continue;
            }
            int guess = scanner.nextInt();
            if (guess < 1 || guess > maxOptions) {
                System.out.println("Invalid option. Please try again.");
                continue;
            }
            return guess;
        }
    }

    static boolean checkAnswer(int guess, int correctAnswer, String option) {
        if (guess == correctAnswer) {
            System.out.println("Correct answer!");
            return true;
        } else {
            System.out.println("Incorrect answer!");
            System.out.println("The correct answer is: " + option);
            return false;
        }
    }

    static void displayScore(int score, int totalQuestions) {
        System.out.printf("Final Result: %d/%d%n", score, totalQuestions);

        if (score == totalQuestions) {
            System.out.println("Perfect score! Excellent work!");
        }
    }

    static boolean askPlayAgain(Scanner scanner) {
        String answer;
        boolean playAgain = false;
        do {
            System.out.println("Would you like to play again? (Yes/No):");
            answer = scanner.next().toLowerCase();
            if (answer.equals("yes")) {
                playAgain = true;
            } else if (answer.equals("no")) {
                playAgain = false;
            } else {
                System.out.println("Invalid input. Please enter Yes or No.");
            }
        } while (!answer.equals("yes") && !answer.equals("no"));
        return playAgain;
    }
}