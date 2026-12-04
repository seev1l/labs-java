import java.io.PrintStream;
import java.util.Locale;
import java.util.Scanner;

public class Lab4 {

    static Scanner in;
    static PrintStream out;

    static double[] readArray(int n) {
        double[] a = new double[n];
        for (int i = 0; i < n; i++) a[i] = in.nextDouble();
        return a;
    }

    static double[][] readMatrix(int n) {
        double[][] m = new double[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) m[i][j] = in.nextDouble();
        return m;
    }

    static void printArray(double[] a, int len) {
        for (int i = 0; i < len; i++) out.print(a[i] + " ");
        out.println();
    }

    static void printMatrix(double[][] m) {
        for (double[] row : m) {
            for (double v : row) out.print(v + "\t");
            out.println();
        }
    }

    // завдання1
    static void array1() {
        out.print("Enter N: ");
        int n = in.nextInt();
        if (n < 1) { out.println("Error: N must be positive"); return; }
        out.print("Enter " + n + " elements of A: ");
        double[] a = readArray(n);

        // first count the positive elements to get the size of B
        int count = 0;
        for (double v : a) if (v > 0) count++;

        double[] b = new double[count];
        int k = 0;
        for (double v : a) {
            if (v > 0) b[k++] = v;
        }

        if (count == 0) out.println("A has no positive elements, B is empty");
        else {
            out.println("Array B (" + count + " elements):");
            printArray(b, count);
        }
    }

    //завдання 2
    static void array2() {
        out.print("Enter N: ");
        int n = in.nextInt();
        if (n < 1) { out.println("Error: N must be positive"); return; }
        out.print("Enter " + n + " elements of A: ");
        double[] a = readArray(n);
        out.print("Enter T: ");
        double t = in.nextDouble();

        int start = -1;
        for (int i = 0; i < n; i++) {
            if (a[i] > t) { start = i; break; }
        }
        if (start == -1) {
            out.println("There is no element greater than T");
            return;
        }
        int index = -1;
        for (int i = start; i < n; i++) {
            if (a[i] > 0 && (index == -1 || a[i] >= a[index])) index = i;
        }

        if (index == -1) out.println("There are no positive elements starting from the first element > T");
        else out.println("Last maximal element = " + a[index] + ", its number: " + (index + 1));
    }

    //завдання3
    static void matrix1() {
        out.print("Enter N: ");
        int n = in.nextInt();
        if (n < 1) { out.println("Error: N must be positive"); return; }
        out.println("Matrix A:");
        double[][] a = readMatrix(n);
        out.println("Matrix B:");
        double[][] b = readMatrix(n);

        double[][] c = new double[n][n];
        double[][] d = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                c[i][j] = a[i][j] + b[i][j];
                d[i][j] = a[i][j] - b[i][j];
            }
        }

        out.println("Matrix C = A + B:");
        printMatrix(c);
        out.println("Matrix D = A - B:");
        printMatrix(d);
    }

    //завдання4
    static void matrix2() {
        out.print("Enter N: ");
        int n = in.nextInt();
        if (n < 1) { out.println("Error: N must be positive"); return; }
        out.println("Enter the matrix:");
        double[][] m = readMatrix(n);

        int row = -1;
        for (int i = 0; i < n && row == -1; i++) {
            boolean allPositive = true;
            for (int j = 0; j < n; j++) {
                if (m[i][j] <= 0) { allPositive = false; break; }
            }
            if (allPositive) row = i;
        }

        if (row == -1) {
            out.println("There is no row with all positive elements");
            return;
        }

        double sum = 0;
        out.print("Row " + (row + 1) + ": ");
        for (int j = 0; j < n; j++) {
            out.print(m[row][j] + " ");
            sum += m[row][j];
        }
        out.println();
        out.println("Sum = " + sum);

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) m[i][j] -= sum;

        out.println("Matrix after decreasing all elements by the sum:");
        printMatrix(m);
    }

    public static void main(String[] args) throws Exception {
        out = new PrintStream(System.out, true, "UTF-8");
        in = new Scanner(System.in, "UTF-8");
        in.useLocale(Locale.US);

        int choice;
        do {
            out.print("\n1 - Arrays, task 1 (array of positive elements)"
                    + "\n2 - Arrays, task 2 (last maximum after first element > T)"
                    + "\n3 - Matrices, task 1 (A + B, A - B)"
                    + "\n4 - Matrices, task 2 (first all-positive row)"
                    + "\n0 - Exit\nChoice: ");
            choice = in.nextInt();
            switch (choice) {
                case 1 -> array1();
                case 2 -> array2();
                case 3 -> matrix1();
                case 4 -> matrix2();
                default -> { }
            }
        } while (choice != 0);
    }
}