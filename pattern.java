import java.util.*;

public class pattern {

    public static void characterHalfPyramid(Scanner sc) {
        System.out.print("Enter number of rows of pattern to be printed : ");
        int n = sc.nextInt();
        char character = 'A';
        // int n = 6;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(character++ + " ");
            }
            System.out.println();
        }
    }

    public static void sandClock(Scanner sc) {
        System.out.print("Enter number of rows of pattern to be printed  : ");
        int n = sc.nextInt() / 2;

        // int n = 6;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j < i; j++) {
                System.out.print("  ");
            }
            for (int j = 2 * n - 1; j >= i; j--) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void mirroredInvertedHalfPyramid(Scanner sc) {
        System.out.print("Enter number of rows of pattern to be printed : ");
        int n = sc.nextInt();

        // int n = 6;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j < i; j++) {
                System.out.print("  ");
            }
            for (int j = n; j >= i; j--) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void mirroredHalfPyramid(Scanner sc) {
        System.out.print("Enter number of rows of pattern to be printed : ");
        int n = sc.nextInt();

        // int n = 6;

        for (int i = 1; i <= n; i++) {
            for (int j = n; j > i; j--) {
                System.out.print("  ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void pyramid(Scanner sc) {
        System.out.print("Enter number of rows of pattern to be printed : ");
        int n = sc.nextInt();

        // int n = 6;

        for (int i = 1; i <= n; i++) {
            for (int j = n; j > i; j--) {
                System.out.print("  ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void numberedHalfPyramid(Scanner sc) {
        System.out.print("Enter number of rows of pattern to be printed : ");
        int n = sc.nextInt();

        // int n = 6;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void invertedHalfPyramid2(Scanner sc) {
        System.out.print("Enter number of rows of pattern to be printed : ");
        int n = sc.nextInt();

        // int n = 5;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void invertedHalfPyramid(Scanner sc) {
        System.out.print("Enter number of rows of pattern to be printed : ");
        int n = sc.nextInt();

        // int n = 5;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void halfPyramid(Scanner sc) {
        System.out.print("Enter number of rows of pattern to be printed : ");
        int n = sc.nextInt();

        // int n = 6;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        // halfPyramid(sc);
        // invertedHalfPyramid2(sc);
        // invertedHalfPyramid(sc);
        // numberedHalfPyramid(sc);
        // pyramid(sc);
        // mirroredHalfPyramid(sc);
        // mirroredInvertedHalfPyramid(sc);
        // sandClock(sc);
        characterHalfPyramid(sc);
        sc.close();
    }
}
