import java.util.*;

public class P77 {
    public static void towerOfHanoi(int n,String i,String h,String f){
        if(n==1){
            System.out.println("Transfer Disk "+n+" from "+i+" to "+f);
            return;
        }
        towerOfHanoi(n-1,i,f,h);
        System.out.println("Transfer disk "+n+" from "+i+" to "+f);
        towerOfHanoi(n-1,h,i,f);
    }
    public static void main(String args[]){
        System.out.print("Enter no. of rings : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("The instruction of moving "+n+" disks from Source to Destination are Written below :");
        towerOfHanoi(n,"Source","Helper","Destination");
        sc.close();
    }
}