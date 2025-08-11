import java.util.*;

public class P111 {
    public static int call(int n){
        if(n==2){
            return 2;
        }else if(n==1){
            return 1;
        }
        return call(n-1)+(n-1)*call(n-2);
    }
    public static void main(String args[]){
        System.out.print("Enter number of people to be invited : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(call(n));
        sc.close();
    }
} 