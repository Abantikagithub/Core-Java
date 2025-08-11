import java.util.*; 

public class P4 {
    public static void main(String args[]){
        System.out.print("Enter a whole number : ");
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        if(n%2==0){
            System.out.print(n);
            System.out.print(" is an even number\n");
        }
        else if(n%2==1){
            System.out.print(n);
            System.out.print(" is an odd number\n");
        }
        else{
            System.out.print("Not a valid input\n");
        }
        sc.close();
    }
}
