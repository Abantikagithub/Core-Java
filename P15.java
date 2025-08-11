import java.util.*;

public class P15 {
    public static void main(String args[]){
        System.out.print("For hollow rectangle\nEnter number of rows : ");
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        System.out.print("Enter number of columns : ");
        int c=sc.nextInt();
        for(int i=1;i<=r;i++){
            for(int j=1;j<=c;j++){
                if(i==1||i==r){
                    System.out.print("*");
                }
                else{
                    if(j==1||j==c){
                        System.out.print("*");
                    }
                    else{
                        System.out.print(" ");
                    }
                }
            }
            System.out.println();
        }
        sc.close();
    }
}