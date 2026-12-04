import java.io.PrintStream;
import java.util.Locale;
import java.util.Scanner;

public class Lab2 {

    static Scanner in;
    static PrintStream out;

    // завдання 1
    static void task1() {
        out.print("Enter real a, b: ");
        double a = in.nextDouble();
        double b = in.nextDouble();

        if (a > b) {
            double s = Math.sin(a);
            double result = (a * a - 1) / (1 + s * s);
            out.println("a > b, result = " + result);
        } else {
            double denominator = 1 + Math.sin(Math.PI * b);
            if (Math.abs(denominator) < 1e-12) {
                out.println("a <= b, but the denominator is 0: the expression is undefined");
            } else {
                out.println("a <= b, result = " + 1 / denominator);
            }
        }
    }

    // завдання 2

    static boolean inRect(double x, double y, double x1, double x2, double y1, double y2) {
        return x >= x1 && x <= x2 && y >= y1 && y <= y2;
    }

    static boolean inCircle(double x, double y, double cx, double cy, double r) {
        double dx = x - cx, dy = y - cy;
        return dx * dx + dy * dy <= r * r;
    }

    static boolean inEllipse(double x, double y, double cx, double cy, double rx, double ry) {
        double dx = (x - cx) / rx, dy = (y - cy) / ry;
        return dx * dx + dy * dy <= 1;
    }

    static boolean inRegion(double x, double y) {
        return inCircle(x, y, -2, 1, 1)
            || inRect(x, y, -2, -1, 1, 2)
            || inRect(x, y, -2, -1, -1, 0)
            || inRect(x, y, -3, -2, -2, -1)
            || inEllipse(x, y, -1, -1.5, 1, 0.5)
            || inRect(x, y, 0, 2, 1, 2)
            || inCircle(x, y, 3, 0, 2)
            || inRect(x, y, 4, 5, 1, 2)
            || inRect(x, y, 4, 5, -2, -1)
            || inRect(x, y, 1, 2, -2, -1);
    }

    static void task2() {
        out.print("Enter point coordinates x, y: ");
        double x = in.nextDouble();
        double y = in.nextDouble();

        if (inRegion(x, y)) out.println("The point (" + x + "; " + y + ") belongs to region D");
        else out.println("The point (" + x + "; " + y + ") does not belong to region D");
    }

    public static void main(String[] args) throws Exception {
        out = new PrintStream(System.out, true, "UTF-8");
        in = new Scanner(System.in, "UTF-8");
        in.useLocale(Locale.US);

        int choice;
        do {
            out.print("\n1 - Task 1\n2 - Task 2\n0 - Exit\nChoice: ");
            choice = in.nextInt();
            switch (choice) {
                case 1 -> task1();
                case 2 -> task2();
                default -> { }
            }
        } while (choice != 0);
    }
}