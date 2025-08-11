import java.util.*;

public class P30 {
    public static void main(String args[]){
        System.out.print("Enter no. of rows to be printed in Palindromic Pattern : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=n;i>0;i--){
            for(int j=i;j>1;j--){
                System.out.print(" ");
            }
            for(int j=n-i+1;j>0;j--){
                System.out.print(j);
            }
            for(int j=1;j<n-i+1;j++){
                System.out.print(j+1);
            }
            System.out.println();
        }
        sc.close();
    }
}
