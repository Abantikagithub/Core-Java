import java.util.*;

public class P122 {
    public static void findPrimeNumbers(int lower_limit, int upper_limit){
        
        for(int i = lower_limit; i <= upper_limit; i++){
            int k=0;
            for(int j = 2; j*j <= i; j++){
                if(i % j == 0){
                    k++;
                    break;
                }
            }
            if(k == 0 && i > 1){
                System.out.print(i + "\t");
            }
        }
    }
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the range in which you want to find prime numbers\nEnter lower limit : ");
        int lower_limit = sc.nextInt();
        System.out.print("Enter upper limit : ");
        int upper_limit = sc.nextInt();

        System.out.println("The prime numbers between " + lower_limit + " and " + upper_limit + " are");
        findPrimeNumbers(lower_limit, upper_limit);
        sc.close();
    }
}
