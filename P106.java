import java.util.*;

public class P106 {
    public static int way;
    public static void ways(int i,int n,int m){
        if(i==n){
            way++;
            return;
        }
        if(i>n){
            return;
        }
        ways(i+1,n,m);
        ways(i+m,n,m);
    }
    public static void main(String args[]){
        System.out.print("Dimension of tile = 1 x m\nEnter m : ");
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        System.out.print("Dimension of floor = n x "+m+"\nEnter n : ");
        int n=sc.nextInt();
        ways(0,n,m);
        System.out.println("Total no. of ways of placing tiles on the floor are "+way);
        sc.close();
    }
}