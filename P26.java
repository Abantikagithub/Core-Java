import java.util.*;

public class P26 {
    public static void main(String args[]){
        System.out.print("Enter no. of rows to be printed in 0-1 Triangle : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if(i%2==j%2){
                    System.out.print("1 ");
                }else{
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}
