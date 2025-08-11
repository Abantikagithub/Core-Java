import java.util.*;

public class P69 {
    public static void sumNumber(int n,int i,int sum){
        if(n==0){
            System.out.println("The sum is "+sum);
            return;
        }
        sum=sum+i;
        i++;
        sumNumber(n-1,i,sum);
    }
    public static void main(String args[]){
        System.out.print("Enter  a natural number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sumNumber(n,1,0);
        sc.close();
    }
}