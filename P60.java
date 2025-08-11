import java.util.*;

public class P60 {
    public static void main(String args[]){
        System.out.print("Enter a number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.print("Enter the position of bit at which you want to put 0 : ");
        int position=sc.nextInt();
        int bitMask=1<<(position-1);
        int newNumber=n&~(bitMask);
        System.out.print("The new number is "+newNumber);
        sc.close();
    }
}
