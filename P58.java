import java.util.*;

public class P58 {
    public static void main(String args[]){
        System.out.print("Enter the number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.print("Enter the position of bit you want to find out : ");
        int position=sc.nextInt();
        int bitMask=1<<(position-1);
        if((bitMask&n)==0){
            System.out.println("Bit "+position+" is 0");
        }else{
            System.out.println("Bit "+position+" is 1");
        }
        sc.close();
    }
}
