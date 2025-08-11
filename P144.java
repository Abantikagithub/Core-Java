import java.util.*;
public class P144 {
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
    public static void main(String args[]) {
        int array[] = inputArray();
        int n = array.length;
        for(int i=0; i<n/2; i++) {
            int t = array[i];
            array[i] = array[n-i-1];
            array[n-i-1] = t;
        }
        printArray(array);
    }
}