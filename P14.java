import java.util.*;

public class P14 {
    public static void main(String args[]){
        System.out.print("For a solid rectangle\nEnter number of rows : ");
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        System.out.print("Enter number of columns : ");
        int c=sc.nextInt();
        for(int i=1;i<=r;i++){
            for(int j=1;j<=c;j++){
                System.out.print("*");
            }
            System.out.print("\n");
        }
        sc.close();
    }
}
