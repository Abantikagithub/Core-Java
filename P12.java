import java.util.*;

public class P12 {
    public static void main(String args[]){
        System.out.print("Enter a natural number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int i=1,s=0;
        while(i<=n){
            s=s+i;
            i++;
        }
        System.out.println("The sum of first "+n+" natural number is "+s);
        sc.close();
    }
}
