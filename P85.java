import java.util.*;

public class P85 {
    public static boolean checkSortedArray(int n,int array[]){
        if(n==1){
            return true;
        }
        if(array[n-2]>=array[n-1]){
            return false;
        }else{
            return checkSortedArray(n-1,array);
        }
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
        if(checkSortedArray(n,array)){
            System.out.println("The given array is sorted (Strictly Increasing)");
        }else{
            System.out.println("The given array is not sorted (Strictly Increasing)");
        }
        sc.close();
    }
}