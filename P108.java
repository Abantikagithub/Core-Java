import java.util.*;

public class P108 {
    public static int way;
    public static void ways(int n,int m){
        if(n==0){
            way++;
            return;
        }
        if(n<0){
            return;
        }
        ways(n-1,m);
        ways(n-m,m);
    }
    public static void main(String args[]){
        System.out.print("Dimension of tile = 1 x m\nEnter m : ");
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        System.out.print("Dimension of floor = n x "+m+"\nEnter n : ");
        int n=sc.nextInt();
        ways(n,m);
        System.out.println("Total no. of ways of placing tiles on the floor are "+way);
        sc.close();
    }
}