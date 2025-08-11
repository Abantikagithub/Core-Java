import java.util.*;

public class P89 {
    public static void removeDuplicates(String string,int index){
        if(index>=string.length()){
            System.out.println("The requird String is : "+string);
            return;
        }
        String newString=string.substring(0,index+1);
        for(int i=index;i<string.length();i++){
            if(string.charAt(i)==string.charAt(index)){}
            else{
                newString=newString+string.charAt(i);
            }
        }
        string=newString;
        removeDuplicates(string,index+1);
    }
    public static void main(String args[]){
        System.out.print("Enter a String : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        removeDuplicates(string,0);
        sc.close();
    }
}