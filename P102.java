import java.util.*;

public class P102 {
    public static int countPaths;
    public static void paths(int x,int y,int i,int j){
        if(x==i){
            return;
        }
        if(y==j){
            countPaths++;
            return;
        }
        paths(x,y,i+1,j);
        paths(x,y,i,j+1);
    }
    public static void main(String args[]){
        System.out.print("For coordinates of final points\nEnter value of x : ");
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        System.out.print("Enter value of y : ");
        int y=sc.nextInt();
        paths(x,y,0,0);
        paths(y,x,0,0);
        System.out.println("Total no. of paths = "+countPaths);
        sc.close();
    }
}