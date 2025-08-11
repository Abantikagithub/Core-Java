import java.util.*;

public class P105 {
    public static int countPaths(int i,int j,int x,int y){
        if(x==i&&y==i){
            return 1;
        }
        if(i>x||j>y){
            return 0;
        }
        return countPaths(i+1,j,x,y)+countPaths(i,j+1,x,y);
    }
    public static void main(String args[]){
        System.out.print("For final point\nEnter value of x : ");
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        System.out.print("Enter value of y : ");
        int y=sc.nextInt();
        System.out.println("Total no. of paths = "+countPaths(0,0,x,y));
        sc.close();
    }
}