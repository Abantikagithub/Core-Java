import java.util.*;

public class P112 {
    public static void printSubsets(int subset[],int n,int index){
        if(n==index){
            print(subset,n,0);
            System.out.println();
            return;
        }
        printSubsets(subset,n,index+1);
        subset[index]=0;
        printSubsets(subset,n,index+1);
        subset[index]=index+1;
    }
    public static void print(int subset[],int n,int index){
        if(index==n){
            return;
        }
        if(subset[index]==0){}
        else{
            System.out.print(subset[index]);
        }
        print(subset,n,index+1);
    }
    public static void main(String args[]){
        System.out.print("Enter a natural number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int set[]=new int[n];
        for(int i=0;i<n;i++){
            set[i]=i+1;
        }
        System.out.println("The subsets are :");
        printSubsets(set,n,0);
        sc.close();
    }
}