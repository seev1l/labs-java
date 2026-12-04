import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Lab {

    static Scanner in;
    static PrintStream out;
    //завдання 1
    static double calcRealReal(double a, double b) {
        return a + (a + b - 1) / (a * a + 2) - Math.pow(a * b, 3);
    }

    static double calcIntReal(int a, int b) {
        double da = a, db = b;
        return da + (da + db - 1) / (da * da + 2) - Math.pow(da * db, 3);
    }

    static int calcRealInt(double a, double b) {
        return (int) calcRealReal(a, b);
    }

    static void task1() {
        out.print("Enter real a, b: ");
        double a = in.nextDouble(), b = in.nextDouble();
        out.println("1) real -> real: " + calcRealReal(a, b));

        out.print("Enter integer a, b: ");
        int ia = in.nextInt(), ib = in.nextInt();
        out.println("2) integer -> real: " + calcIntReal(ia, ib));

        out.print("Enter real a, b: ");
        a = in.nextDouble();
        b = in.nextDouble();
        out.println("3) real -> integer: " + calcRealInt(a, b));
    }

    //завдання 2
    static void task2() {
        out.print("Enter a, b (a < b): ");
        double a = in.nextDouble(), b = in.nextDouble();
        if (!(a < b)) {
            out.println("Error: a must be less than b");
            return;
        }
        out.print("Enter n (<= 200): ");
        int n = in.nextInt();
        if (n < 1 || n > 200) {
            out.println("Error: n must be between 1 and 200");
            return;
        }

        double[] x = new double[n];
        out.print("Enter " + n + " numbers: ");
        for (int i = 0; i < n; i++) x[i] = in.nextDouble();

        double sum = 0, prod = 1, max = 0, min = 0;
        boolean hasLess = false, hasGreater = false, hasInRange = false;

        for (double v : x) {
            if (v < a) { sum += v; hasLess = true; }
            if (v > b) { prod *= v; hasGreater = true; }
            if (v >= a && v <= b) {
                if (!hasInRange) { max = min = v; hasInRange = true; }
                else {
                    if (v > max) max = v;
                    if (v < min) min = v;
                }
            }
        }

        if (hasLess) out.println("Sum of X(i) < a: " + sum);
        else out.println("No elements < a (sum = 0)");
        if (hasGreater) out.println("Product of X(i) > b: " + prod);
        else out.println("No elements > b");
        if (hasInRange) out.println("max = " + max + ", min = " + min);
        else out.println("No elements in [a, b]");
    }

    //завдання 3
    static void task3() {
        out.print("Enter n (<= 15): ");
        int n = in.nextInt();
        if (n < 1 || n > 15) {
            out.println("Error: n must be between 1 and 15");
            return;
        }

        double[][] a = new double[n][n];
        double[][] b = new double[n][n];
        double[][] x = new double[n][n];

        out.println("Matrix A:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) a[i][j] = in.nextDouble();
        out.println("Matrix B:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) b[i][j] = in.nextDouble();

        for (int i = 0; i < n; i++) {
            double max = b[i][0];
            for (int j = 1; j < n; j++)
                if (b[i][j] > max) max = b[i][j];
            for (int j = 0; j < n; j++) x[i][j] = a[i][j] * max;
        }

        out.println("Matrix X:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) out.print(x[i][j] + "\t");
            out.println();
        }
    }

    //завдання 4
    static boolean isEnglishLetter(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    static boolean hasDoubleLetters(String word) {
        for (int i = 1; i < word.length(); i++) {
            if (Character.toLowerCase(word.charAt(i)) ==
                Character.toLowerCase(word.charAt(i - 1))) {
                return true;
            }
        }
        return false;
    }

    static void task4() {
        in.nextLine();
        out.print("Enter English text: ");
        String text = in.nextLine();

        StringBuilder rest = new StringBuilder();
        List<String> doubles = new ArrayList<>();
        StringBuilder word = new StringBuilder();

        for (int i = 0; i <= text.length(); i++) {
            char c = i < text.length() ? text.charAt(i) : ' ';
            boolean letter = i < text.length() && (isEnglishLetter(c) || c == '\'');
            if (letter) {
                word.append(c);
            } else {
                if (word.length() > 0) {
                    String w = word.toString();
                    if (hasDoubleLetters(w)) doubles.add(w);
                    else rest.append(w);
                    word.setLength(0);
                }
                if (i < text.length()) rest.append(c);
            }
        }

        out.println("Words with doubled letters: " + String.join(" ", doubles));
        out.println("Remaining text: " + rest);
    }

    public static void main(String[] args) throws Exception {
        out = new PrintStream(System.out, true, "UTF-8");
        in = new Scanner(System.in, "UTF-8");
        in.useLocale(Locale.US);

        int choice;
        do {
            out.print("\n1 - Task 1\n2 - Task 2\n3 - Task 3\n4 - Task 4\n0 - Exit\nChoice: ");
            choice = in.nextInt();
            switch (choice) {
                case 1 -> task1();
                case 2 -> task2();
                case 3 -> task3();
                case 4 -> task4();
                default -> { }
            }
        } while (choice != 0);
    }
}