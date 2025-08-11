import java.util.*;

public class P45 {
    public static void main(String args[]){
        System.out.print("Enter no. of terms to be printed : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a=0,b=1;
        int sum=a+b;
        System.out.print("The fibonacci series is\t");
        if(n==1){
            System.out.print("0\t");
        }
        else if(n==2){
            System.out.print("0\t1");
        }
        else{
            System.out.print(a+"\t"+b+"\t");
        }
        for(int i=2;i<n;i++){
            System.out.print(sum+"\t");
            a=b;
            b=sum;
            sum=a+b;
        }
        sc.close();
    }
}
