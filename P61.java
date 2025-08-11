import java.util.*;

public class P61 {
    public static void main(String args[]){
        System.out.print("Enter a number : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.print("Enter position you want to change : ");
        int position=sc.nextInt();
        System.out.print("Whether you want to put 0 or 1 in the given position\nEnter here (0 or 1): ");
        int operation=sc.nextInt();
        int bitMask=1<<(position-1);
        if(operation==0){
            int newNumber=n&~(bitMask);
            System.out.println("The new number is "+newNumber);
        }
        else if(operation==1){
            int newNumber=n|bitMask;
            System.out.println("The new number is "+newNumber);
        }else{
            System.out.println("Invalid Input");
        }
        sc.close();
    }
}
