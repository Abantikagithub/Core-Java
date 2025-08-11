import java.util.*;
public class P3 {
    public static void main(String[] args){
        System.out.print("Enter your age : ");
        Scanner sc =new Scanner(System.in);
        int n = sc.nextInt();
        if(n>=18){
            System.out.print("You are an adult\n");
        }
        else{
            System.out.print("You are not an adult\n");
        }
        sc.close();
    }
}
