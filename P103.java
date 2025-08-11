import java.util.*;

public class P103 {
    public static int countPath=0;
    public static void countPaths(int x,int y){
        if(x==0&&y==0){
            countPath++;
            return;
        }
        if(x<0||y<0){
            return;
        }
        countPaths(x-1,y);
        countPaths(x,y-1);
    }
    public static void main(String args[]){
        System.out.print("For final point\nEnter value of x : ");
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        System.out.print("Enter value of y : ");
        int y=sc.nextInt();
        countPaths(x,y);
        System.out.println("Total no. of paths = "+countPath);
        sc.close();
    }
}