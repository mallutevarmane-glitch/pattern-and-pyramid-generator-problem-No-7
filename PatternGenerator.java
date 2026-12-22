import java.util.Scanner;

public class PatternGenerator {

    static void printRow(int spaces, int count) {
        for (int i = 0; i < spaces; i++) System.out.print(" ");
        for (int i = 0; i < count; i++) System.out.print("*");
        System.out.println();
    }

    static void rightTriangle(int n) {
        for (int i = 1; i <= n; i++) printRow(0, i);
    }

    static void pyramid(int n) {
        for (int i = 1; i <= n; i++) printRow(n - i, 2 * i - 1);
    }

    static void invertedPyramid(int n) {
        for (int i = n; i >= 1; i--) printRow(n - i, 2 * i - 1);
    }

    static void numberPyramid(int n) {
        for (int i = 1; i <= n; i++) {
            for (int s = 0; s < n - i; s++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print(j + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1.Right Triangle 2.Pyramid 3.Inverted Pyramid 4.Number Pyramid 5.Exit");
            System.out.print("Enter choice: ");
            if (!sc.hasNextInt()) break;
            int choice = sc.nextInt();
            if (choice == 5) break;
            if (choice < 1 || choice > 5) {
                System.out.println("Invalid choice");
                continue;
            }
            System.out.print("Enter rows (1-20): ");
            if (!sc.hasNextInt()) break;
            int n = sc.nextInt();
            if (n < 1 || n > 20) {
                System.out.println("Invalid number of rows");
                continue;
            }
            switch (choice) {
                case 1: rightTriangle(n); break;
                case 2: pyramid(n); break;
                case 3: invertedPyramid(n); break;
                case 4: numberPyramid(n); break;
            }
        }
        System.out.println("Program ended");
        sc.close();
    }
}
