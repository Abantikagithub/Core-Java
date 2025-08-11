import java.util.*;

public class P46 {
    public static void main(String args[]){
        System.out.print("Enter no. of elements in the array : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int array[]=new int[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter element "+i+" : ");
            array[i]=sc.nextInt();
        }
        System.out.print("The array is\t");
        for(int i=0;i<n;i++){
            System.out.print(array[i]+"\t");
        }
        System.out.print("\nEnter the element you want to find out : ");
        int x=sc.nextInt();
        for(int i=0;i<n;i++){
            if(x==array[i]){
                System.out.println("The index at which "+x+" occurs is "+i);
            }
        }
        sc.close();
    }
}