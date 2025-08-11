import java.util.*;

public class P19 {
    public static void main(String args[]){
        System.out.print("Enter number of rows to be printed in Half Pyramid (rotated by 180 deg.) : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=n-1,z;
        for(int i=0;i<n;i++,k--){
            z=k;
            for(int j=0;j<n;j++,z--){
                if(z>0){
                    System.out.print(" ");
                }
                else{
                    System.out.print("*");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}