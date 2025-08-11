import java.util.*;

public class P64 {
    public static void main(String args[]){
        System.out.print("Enter no. of elements in the array : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int array[]=new int[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter element "+(i+1)+" : ");
            array[i]=sc.nextInt();
        }
        for(int i=0;i<n-1;i++){
            int min=i;
            for(int j=i+1;j<n;j++){
                if(array[j]<array[min]){
                    min=j;
                }
            }
            int temp=array[min];
            array[min]=array[i];
            array[i]=temp;
        }

        System.out.print("The sorted array is\t");
        for(int i=0;i<n;i++){
            System.out.print(array[i]+"\t");
        }
        sc.close();
    }
}