import java.util.*;

public class P24 {
    public static void main(String args[]){
        System.out.print("Enter no. of rows to be printed in the 0-1 Triangle : ");
        Scanner sc=new Scanner(System.in);
        int s=1;
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if(i%2==1&&j==1){

                }
                else if(s==1){
                    s--;
                }
                else if(s==0){
                    s++;
                }
                System.out.print(s+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
