import java.util.*;

public class P44 {
    public static void main(String args[]){
        System.out.print("For Calculating G.C.D\nEnter 1st number : ");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        System.out.print("Enter 2nd number : ");
        int b=sc.nextInt();
        int gcd=1;
        if(a>b){
            for(int i=1;i<=b;i++){
                if(a%i==0&&b%i==0){
                    gcd=i;
                }
            }
        }
        else if(a<b){
            for(int i=1;i<=a;i++){
                if(a%i==0&&b%i==0){
                    gcd=i;
                }
            }
        }else{
            gcd=a;
        }
        System.out.println("G.C.D of "+a+" and "+b+" = "+ gcd);
        sc.close();
    }
}