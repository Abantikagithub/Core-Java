import java.util.*;

public class P40 {
    public static double circumference(int r){
        return 2*3.14*r;
    }
    public static void main(String args[]){
        System.out.print("Enter radius of the circle : ");
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        System.out.println("The cicumference of circle of radius "+r+" is "+circumference(r));
        sc.close();
    }
}
