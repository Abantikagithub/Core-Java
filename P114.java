import java.util.*;

public class P114 {
    public static void printSubsets(ArrayList<Integer>subset,int n){
        if(n==0){
            print(subset,0);
            System.out.println();
            return;
        }
        subset.add(n);
        printSubsets(subset,n-1);

        subset.remove(subset.size()-1);
        printSubsets(subset,n-1);
    }
    public static void print(ArrayList<Integer>subset,int index){
        if(index==subset.size()){
            return;
        }
        System.out.print(subset.get(index)+" ");
        print(subset,index+1);
    }
    public static void main(String args[]){
        System.out.print("Enter a natural number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("The subsets are :");
        ArrayList<Integer>subset=new ArrayList<>();
        printSubsets(subset,n);
        sc.close();
    }
}