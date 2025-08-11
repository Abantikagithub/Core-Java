import java.util.*;

public class P43 {
    public static void main(String args[]){
        System.out.print("To find out x raised to the power n\nEnter x : ");
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        System.out.print("Enter n : ");
        int n=sc.nextInt();
        int xn=1;
        for(int i=0;i<n;i++){
            xn=xn*x;
        }
        System.out.println("The value of "+x+" raised to the power "+n+" = "+xn);
        sc.close();
    }
}
