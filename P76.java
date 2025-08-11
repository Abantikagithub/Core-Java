import java.util.*;

public class P76 {
    public static void towerOfHanoi(int n,String source,String helper,String destination){
        if(n==1){
            System.out.println("Transfer disk "+n+" from "+source+" to "+destination);
            return;
        }
        towerOfHanoi(n-1,source,destination,helper);
        System.out.println("Transfer disk "+n+" from "+source+" to "+destination);
        towerOfHanoi(n-1,helper,source,destination);
    }
    public static void main(String args[]){
        System.out.print("Enter no. of disks you want to put on the Tower of Hanoi : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        towerOfHanoi(n,"S","H","D");
        sc.close();
    }
}