import java.util.Scanner;
public class P148 {
    public static void printAnArray(int array[]) {
        int n = array.length;
        System.out.print("Given array is : ");
        for(int  i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    public static void printAnArray(int arr[], int max[]) {
        int n = arr.length;
        System.out.print("Given array is : ");
        for(int  i = 0; i < n; i++) {
            System.out.print(arr[max[i]] + " ");
        }
        System.out.println();
    }

    public static int minJumps(int arr[]) {
        int jumps = 0, n = arr.length, max[] = new int[n], checker = 0;
        max[0] = 0; 
        for(int i = 1; i < n; i++) {
            max[i] = arr[max[i - 1]] > arr[i] + i - max[i - 1] ? max[i - 1] : i;
        }
        printAnArray(arr, max);
        while(checker < n) {
            // System.out.println(checker);
            // System.out.println(arr[checker]);
            if(arr[checker] == 0) return -1;
            for(int i = checker; i < arr[checker]; i++) {
                
            }
            checker += arr[max[checker]];
            jumps++;
        }
        return jumps;
    }

    public static void main(String[] args) {
        // int arr[] = {1, 3, 5, 8, 9, 2, 6, 7, 6, 8, 9};
        // int arr2[] = {1, 4, 3, 2, 6, 7};
        // int arr3[] = {2, 6, 1, 1, 1, 1, 1};
        // int arr4[] = {1, 1, 1, 5, 1, 1, 1, 1, 1, 1, 1};
        // printAnArray(arr4);
        Scanner sc = new Scanner(System.in);
        int arr5[] = {25, 27, 14, 17, 2, 17, 10, 27, 14, 26, 20, 2, 11, 2, 29, 26, 0, 8, 5, 16, 25, 18, 21, 0, 27, 12, 21, 14, 0, 0, 19, 13, 8, 23, 28, 30, 23, 25, 24, 9, 10, 19, 3, 26, 2, 7, 10, 15, 19, 8, 26, 21, 5, 5, 15, 19, 27, 24, 4, 12, 12, 24, 9, 22, 3, 20, 15, 26, 14, 7, 5, 14, 16, 25, 0, 28, 2, 19};
        printAnArray(arr5);
        // System.out.println(minJumps(arr));
        // System.out.println(minJumps(arr2));
        // System.out.println(minJumps(arr3));
        // System.out.println(minJumps(arr4));
        System.out.println(minJumps(arr5));

        sc.close();
    }
}
