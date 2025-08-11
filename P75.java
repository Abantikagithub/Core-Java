import java.util.*;

public class P75 {
    public static int calculatePower(int x,int n){
        if(n==1){
            return x;
        }else if(n==0){
            return 1;
        }
        int pow;
        if(n%2==0){
            pow=calculatePower(x,n/2)*calculatePower(x,n/2);
        }else{
            pow=calculatePower(x,n/2)*calculatePower(x,n/2)*x;
        }
        return pow;
    }
    public static void main(String args[]){
        System.out.print("Enter an integer : ");
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        System.out.print("Enter the index/power : ");
        int n=sc.nextInt();
        System.out.print(x+"^"+n+" = "+calculatePower(x,n));
        sc.close();
    }
}