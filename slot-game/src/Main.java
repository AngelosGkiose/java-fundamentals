import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int balance = 100;
        String[] row;

        System.out.println("*********");
        System.out.println(" Welcome to Java Slots ");
        System.out.println("Symbols:🍒 🍌 ⭐ 🍇 💎 ");
        while (balance > 0) {
            int bet = getBetAmount(scanner, balance);
            balance -= bet;
            System.out.println("Spinning...");
            row = spinRow(random);
            printRow(row);
            int payout = getPayout(row, bet);
            if (payout > 0) {
                System.out.println("You Won $" + payout);
                balance += payout;
            } else {
                System.out.println("You Lost !!");
            }
            if (balance == 0) {
                break;
            }
            boolean playAgain = askPlayAgain(scanner);
            if (!playAgain) {
                break;
            }
        }
        System.out.println("GAME OVER! Your final balance is $" + balance);
        scanner.close();
    }

    static String[] spinRow(Random random) {
        String[] Symbols = {"🍒", "🍌", "⭐", "🍇", "💎"};
        String[] row = new String[3];
        for (int i = 0; i < row.length; i++) {
            row[i] = Symbols[random.nextInt(Symbols.length)];
        }
        return row;
    }

    static int getBetAmount(Scanner scanner, int balance) {
        while (true) {
            int bet;
            System.out.println("Current balance is $" + balance);
            System.out.print("Place your bet amount: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input.Please enter a number.");
                scanner.next();
                continue;
            }
            bet = scanner.nextInt();
            if (bet > balance) {
                System.out.println("Insufficient funds");
                continue;
            }
            if (bet <= 0) {
                System.out.println("Bet must be greater than zero");
                continue;
            }
            return bet;
        }


    }

    static void printRow(String[] row) {
        System.out.println("*****************");
        System.out.println("| " + String.join(" | ", row) + " |");
        System.out.println("*****************");
        System.out.println();
    }

    static int getPayout(String[] row, int bet) {
        if (row[0].equals(row[1]) && row[1].equals(row[2])) {
            return switch (row[0]) {
                case "🍒" -> bet * 3;
                case "🍌" -> bet * 4;
                case "⭐" -> bet * 5;
                case "🍇" -> bet * 10;
                case "💎" -> bet * 20;
                default -> 0;
            };
        }
        if (row[0].equals(row[1]) || row[1].equals(row[2])) {
            return switch (row[1]) {
                case "🍒" -> bet * 2;
                case "🍌" -> bet * 3;
                case "⭐" -> bet * 4;
                case "🍇" -> bet * 5;
                case "💎" -> bet * 10;
                default -> 0;
            };
        }
        return 0;
    }

    static boolean askPlayAgain(Scanner scanner) {
        String answer;
        do {
            System.out.print("Do you want to play again? (Yes/No): ");
            answer = scanner.next().toLowerCase();
            if (!answer.equals("yes") && !answer.equals("no")) {
                System.out.println("Invalid input. Please try again.");
            }
        } while (!answer.equals("yes") && !answer.equals("no"));
        return answer.equals("yes");
    }
}