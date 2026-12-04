import java.io.PrintStream;
import java.util.Locale;
import java.util.Scanner;

public class Lab3 {

    static Scanner in;
    static PrintStream out;

    //завдання 1
    static void task1() {
        out.print("Enter natural n (1..20): ");
        int n = in.nextInt();
        if (n < 1 || n > 20) {
            out.println("Error: n must be between 1 and 20 (larger values overflow long)");
            return;
        }

        long product = 1;
        for (int i = 1; i <= n; i++) {
            product *= i;
        }
        out.println(n + "! = " + product);
    }

    //завдання 2
    static void task2() {
        out.println("    x     |    y = x^3");
        out.println("----------+-----------");
        for (int i = 0; i <= 6; i++) {
            double x = 2 + 0.5 * i;
            double y = x * x * x;
            out.printf(Locale.US, "  %5.1f   |  %8.3f%n", x, y);
        }
    }

    //завдання 3
    static double fact(int k) {
        double f = 1;
        for (int i = 2; i <= k; i++) {
            f *= i;
        }
        return f;
    }

    // a)
    static double sumA(int n, double x) {
        double sum = 0;
        for (int s = 1; s <= 20; s++) {
            sum += 1 / fact(n + s) * Math.pow(x / (2.0 * s), 2 * s);
        }
        return sum;
    }

    // б)
    static double sumB(int n, double x) {
        double sum = 0;
        for (int s = 1; s <= 20; s++) {
            sum += Math.pow(x, s + 1) / (fact(n + s + 10) - fact(s));
        }
        return sum;
    }

    // в)
    static double sumC(int n, double x) {
        double sum = 0;
        for (int s = 1; s <= 20; s++) {
            sum += 1 / fact(Math.abs(s - n)) * Math.pow(x / (2.0 * s), 2 * s);
        }
        return sum;
    }

    // г)
    static double sumD(int n, double x) {
        double sum = 0;
        for (int s = 1; s <= 10; s++) {
            sum += 1 / fact(n + s) * Math.pow(x / 2, s);
        }
        return sum;
    }

    static void task3() {
        out.print("Enter natural n and real x: ");
        int n = in.nextInt();
        double x = in.nextDouble();
        if (n < 1) {
            out.println("Error: n must be a natural number");
            return;
        }

        out.println("a) " + sumA(n, x));
        out.println("b) " + sumB(n, x));
        out.println("c) " + sumC(n, x));
        out.println("d) " + sumD(n, x));
    }

    public static void main(String[] args) throws Exception {
        out = new PrintStream(System.out, true, "UTF-8");
        in = new Scanner(System.in, "UTF-8");
        in.useLocale(Locale.US);

        int choice;
        do {
            out.print("\n1 - Task 1\n2 - Task 2\n3 - Task 3\n0 - Exit\nChoice: ");
            choice = in.nextInt();
            switch (choice) {
                case 1 -> task1();
                case 2 -> task2();
                case 3 -> task3();
                default -> { }
            }
        } while (choice != 0);
    }
}