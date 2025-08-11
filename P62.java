import java.util.*;

public class P62 {
    public static void main(String args[]){
        System.out.print("Enter no. of elements in the array : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int array[]=new int[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter element "+(i+1)+" : ");
            array[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            int max=array[0];
            int k=0;
            for(int j=0;j<n-i;j++){
                if(max<array[j]){
                    max=array[j];
                    k=j;
                }
            }
            array[k]=array[n-i-1];
            array[n-i-1]=max;
        }
        System.out.print("The sorted array is\t");
        for(int i=0;i<n;i++){
            System.out.print(array[i]+"\t");
        }
        sc.close();
    }
}