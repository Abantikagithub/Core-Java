import java.util.*;

public class P99 {
    public static void permutations(String string,int index,String newString,int i){
        if(newString.length()==i){
            System.out.println(newString);
            return;
        }
        if(index==string.length()){
            return;
        }
        permutations(string,index+1,newString,i);
        newString=newString+string.charAt(index);
        permutations(string.substring(0,index)+string.substring(index+1),0,newString,i);
    }
    public static void main(String args[]){
        System.out.print("Enter a string : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        System.out.println("All possible combinations of String "+string+" are : ");
        permutations(string,0,"",string.length());
        sc.close();
    }
}