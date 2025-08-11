import java.util.*;

public class P20 {
    public static void main(String args[]){
        System.out.print("Enter number of rows in the Half Pyramid (rotated by 180 deg.) : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=n-i-1;j>0;j--){
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}
