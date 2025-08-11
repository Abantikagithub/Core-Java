import java.util.*;

public class P97 {
    public static String keypad[]={".","abc","def","ghi","jkl","mno","pqrs","tu","vwx","yz"};
    public static void keyboardCombination(String number,int index,String combination,int i){
        if(index==number.length()){
            System.out.println(combination);
            return;
        }
        int digit=number.charAt(index)-'0';
        if(i==keypad[digit].length()){
            return;
        }
        keyboardCombination(number,index+1,combination+keypad[digit].charAt(i),0);
        keyboardCombination(number,index,combination,i+1);
    }
    public static void main(String args[]){
        System.out.print("Enter a number : ");
        Scanner sc=new Scanner(System.in);
        String number=sc.next();
        System.out.println("The keypad combinations are");
        keyboardCombination(number,0,"",0);
        sc.close();
    }
}