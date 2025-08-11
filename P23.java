import java.util.*;

public class P23 {
    public static void main(String args[]){
        System.out.print("Enter no. of rows in the Floyd's Triangle : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int s=0;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                s++;
                System.out.print(s+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
