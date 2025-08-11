import java.util.Scanner;

public class P145 {
    public static int[] inputArray() {
        System.out.print("Enter number of elements in the array : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int array[] = new int[n];

        System.out.println("Enter elements :\n");
        for(int i=0; i<n; i++) {
            System.out.print("Enter element " + (i+1) + " : ");
            array[i] = sc.nextInt();
        }
        sc.close();
        return array;
    }
    public static void printArray(int array[]) {
        System.out.print("The required array is : ");
        for(int i=0; i<array.length; i++) {
            System.out.print(array[i] + "\t");
        }
    }
    public static void main(String[] args) {
        int array[] = inputArray();
        int n = array.length;
        int max = array[0], min = array[0];
        for(int i=1; i<n; i++) {
            if(max < array[i]) {
                max = array[i];
            }
            else if(min > array[i]) {
                min = array[i];
            }
        }
        System.out.println("\nMaximum element = " + max + "\nMinimum element = " + min);
    }
}