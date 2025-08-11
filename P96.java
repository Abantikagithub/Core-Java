import java.util.*;

public class P96 {
    public static void subsequences(String string,int index,String newString,HashSet<String>set){
        if(index==string.length()){
            if(set.contains(newString)){

            }else{
                System.out.println(newString);
                set.add(newString);
            }
            return;
        }
        subsequences(string,index+1,newString+string.charAt(index),set);
        subsequences(string,index+1,newString,set);
    }
    public static void main(String args[]){
        System.out.print("Enter a String : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        System.out.println("The subsequences of the String "+string+" are ");
        HashSet<String>set=new HashSet<>();
        subsequences(string,0,"",set);
        sc.close();
    }
}