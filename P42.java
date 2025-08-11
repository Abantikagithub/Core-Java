import java.util.*;

public class P42 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=0,b=0,c=0;
        for(int i=1;i>0;i++){
            System.out.print("Enter number here : ");
            int n=sc.nextInt();
            if(n>0){
                a++;
            }
            else if(n<0){
                b++;
            }
            else if (n==0){
                c++;
            }
            System.out.print("Do you want to exit ? (Enter 1 to exit or 0 to continue)\nEnter here : ");
            int d=sc.nextInt();
            if(d==1){
                break;
            }
        }
        System.out.println("No. of positive numbers entered : "+a);
        System.out.println("No. of negative numbers entered : "+b);
        System.out.println("No.of zeros entered : "+c);
        sc.close();
    }
}