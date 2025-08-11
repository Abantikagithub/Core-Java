import java.util.*;

public class P118 {
    public static void permutations(String string,int index,String permutation){
        if(string.length()==0){
            System.out.println(permutation);
            return;
        }
        if(index>=string.length()){
            return;
        }
        permutations(string.substring(0,index)+string.substring(index+1),0,permutation+string.charAt(index));
        permutations(string,index+1,permutation);
    }
    public static void main(String args[]){
        System.out.print("Enter a string : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        System.out.println("All permutations of String "+string+" are");
        permutations(string,0,"");
        sc.close();
    }
}