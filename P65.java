import java.util.*;

public class P65 {
    public static void main(String args[]){
        System.out.print("Enter no. of elements in the array : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int array[]=new int[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter element "+(i+1)+" : ");
            array[i]=sc.nextInt();
        }
        // Insertion Sort
        // for(int i=1;i<n;i++){
        //     int t=array[i];
        //     for(int j=0;j<i;j++){
                
        //     }
        // }

        System.out.print("The sorted array is\t");
        for(int i=0;i<n;i++){
            System.out.print(array[i]+"\t");
        }
        sc.close();
    }
}