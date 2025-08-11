import java.util.*;

public class P104 {
    public static int countPaths(int x,int y){
        if(x==0&&y==0){
            return 1;
        }
        if(x<0||y<0){
            return 0;
        }
        return countPaths(x-1,y)+countPaths(x,y-1);
    }
    public static void main(String args[]){
        System.out.print("For final point\nEnter value of x : ");
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        System.out.print("Enter value of y : ");
        int y=sc.nextInt();
        System.out.println("Total no. of paths = "+countPaths(x,y));
        sc.close();
    }
}