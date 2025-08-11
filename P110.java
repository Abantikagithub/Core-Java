import java.util.*;

public class P110 {
    public static int way=0;
    public static void ways(int n,int i){
        if(i>1){
            ways(n,i-1);
        }
        if(n==2){
            way=way+2;
            return;
        }else if(n==1){
            way++;
            return;
        }else if(n<1){
            return;
        }
        ways(n-1,0);
        ways(n-2,n-1);
    }
    public static void main(String args[]){
        System.out.print("Enter number of people to be invited : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ways(n,0);        
        System.out.println(way);
        sc.close();
    }
} 