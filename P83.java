import java.util.*;

public class P83 {
    public static void checkSortedArray(int n,int array[]){
        if(array[n-1]<=array[n-2]){
            System.out.println("The array is not sorted (Strictly Increasing)");
            return;
        }
        if(n==2){
            System.out.println("The array is sorted (Strictly Increasing)");
            return;
        }
        checkSortedArray(n-1,array);
    }
    public static void main(String args[]){
        System.out.print("Enter no. of elements in the array : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int array[]=new int[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter element "+(i+1)+" : ");
            array[i]=sc.nextInt();
        }
        checkSortedArray(n,array);
        sc.close();
    }
}