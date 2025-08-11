import java.util.*;

public class P123 {
    public static void main(String args[]){
        System.out.print("Enter the year you want to check whether it's a leap year or not : ");
        Scanner sc =new Scanner (System.in);
        int year = sc.nextInt();
        System.out.print("\nResult : ");
        if(year % 4 == 0) {
            if(year % 100 == 0) {
                if(year % 400 == 0) {
                    System.out.println(year + " is a leap year");
                } else {
                    System.out.println(year + " is a leap year");
                }
            } else {
                System.out.println(year + " is a leap year");
            }
        } else {
            System.out.println(year + " is not a leap year");
        }
        sc.close();
    }
}