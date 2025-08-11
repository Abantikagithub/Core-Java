import java.util.*;

public class P22 {
    public static void main(String args[]){
        System.out.print("Enter no. of rows in the Inverted Half Pyramid With Numbers : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=n;i>0;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
