package calculator;

import java.util.Scanner;

public class Main {

    private static final String RESET = "\u001B[0m";
    private static final String BOLD = "\u001B[1m";
    private static final String CYAN = "\u001B[36m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED = "\u001B[31m";
    private static final String BLUE = "\u001B[34m";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calc = new Calculator();

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print(CYAN + "  Enter choice: " + RESET);
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> performBinaryOp(scanner, calc, "+");
                case "2" -> performBinaryOp(scanner, calc, "-");
                case "3" -> performBinaryOp(scanner, calc, "*");
                case "4" -> performBinaryOp(scanner, calc, "/");
                case "5" -> performBinaryOp(scanner, calc, "%");
                case "6" -> performBinaryOp(scanner, calc, "^");
                case "7" -> performSqrt(scanner, calc);
                case "8" -> {
                    System.out.println(YELLOW + "\n  Last Result: " + BOLD + calc.getLastResult() + RESET);
                }
                case "9" -> {
                    System.out.println(BLUE + "\n  ── Calculation History ──");
                    System.out.println(calc.getHistory() + RESET);
                }
                case "0" -> {
                    calc.clearHistory();
                    System.out.println(GREEN + "  History cleared." + RESET);
                }
                case "q", "Q" -> {
                    System.out.println(GREEN + "\n  Bye <333 Thanks for using my Java Calculator.\n" + RESET);
                    running = false;
                }
                default -> System.out.println(RED + "  Oops! invalid option. Please try again." + RESET);
            }
        }

        scanner.close();
    }

    private static void performBinaryOp(Scanner scanner, Calculator calc, String op) {
        try {
            double a = readDouble(scanner, "  Enter first number : ");
            double b = readDouble(scanner, "  Enter second number: ");
            double result = switch (op) {
                case "+" -> calc.add(a, b);
                case "-" -> calc.subtract(a, b);
                case "*" -> calc.multiply(a, b);
                case "/" -> calc.divide(a, b);
                case "%" -> calc.modulus(a, b);
                case "^" -> calc.power(a, b);
                default -> throw new IllegalArgumentException("Unknown operator");
            };
            printResult(a, op, b, result);
        } catch (ArithmeticException e) {
            System.out.println(RED + "  " + e.getMessage() + RESET);
        } catch (NumberFormatException e) {
            System.out.println(RED + "  Invalid number entered." + RESET);
        }
    }

    private static void performSqrt(Scanner scanner, Calculator calc) {
        try {
            double a = readDouble(scanner, "  Enter number: ");
            double result = calc.squareRoot(a);
            System.out.printf("%n  √%.4f  =  %s%.4f%s%n%n", a, GREEN + BOLD, result, RESET);
        } catch (ArithmeticException e) {
            System.out.println(RED + "  " + e.getMessage() + RESET);
        } catch (NumberFormatException e) {
            System.out.println(RED + "  Invalid number entered." + RESET);
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        System.out.print(CYAN + prompt + RESET);
        return Double.parseDouble(scanner.nextLine().trim());
    }

    private static void printResult(double a, String op, double b, double result) {
        System.out.printf("%n  %.4f  %s  %.4f  =  %s%.4f%s%n%n",
                a, op, b, GREEN + BOLD, result, RESET);
    }

    private static void printMenu() {
        System.out.println(BOLD + "  ── Operations ─────────────────────────" + RESET);
        System.out.println("  1  Addition          (+)");
        System.out.println("  2  Subtraction        (-)");
        System.out.println("  3  Multiplication     (*)");
        System.out.println("  4  Division           (/)");
        System.out.println("  5  Modulus            (%)");
        System.out.println("  6  Power              (^)");
        System.out.println("  7  Square Root        (√)");
        System.out.println(BOLD + "  ── Utilities ────────────────────────────" + RESET);
        System.out.println("  8  Show Last Result");
        System.out.println("  9  Show History");
        System.out.println("  0  Clear History");
        System.out.println("  q  Quit");
        System.out.println(BOLD + "  ─────────────────────────────────────────" + RESET);
    }
}