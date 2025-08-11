import java.util.*;

public class P127 {
    public static void main (String args[]) {
        System.out.print("For Hollow rectangle\nEnter number of rows : ");
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        System.out.print("Enter number of columns : ");
        int columns = sc.nextInt();
        System.out.println("\nThe required pattern is :\n");

        for(int i=0; i<rows; i++) {
            for(int j=0; j<columns; j++) {
                if(i == 0 || i == rows-1 || j == 0 || j == columns-1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}