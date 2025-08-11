import java.util.*;

public class P18 {
    public static void main(String args[]){
        System.out.print("Enter number of rows to be printed in the inverted Half Pyramid : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=n;i>0;i--){
            for(int j=0;j<i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}
