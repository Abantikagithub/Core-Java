import java.util.*;

public class P41 {
    public static void voteEligibility(int n){
        if(n>=18){
            System.out.println("\nThe person is eligible to vote");
        }
        else if(n>=0){
            System.out.println("The person is not eligible to vote");
        }else{
            System.out.println("Invalid Input");
        }
    }
    public static void main(String args[]){
        System.out.print("Enter age of the person : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        voteEligibility(n);
        sc.close();
    }
}
