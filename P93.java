import java.util.*;

public class P93 {
    public static void subsequences(String string,boolean array[],int index){
        if(index==string.length()){
            return;
        }
        subsequences(string,array,index+1);
        if(index==string.length()-1){
            subsequenceCharacter(string,array,0);
        }
        array[index]=true;
        subsequences(string,array,index+1);
        if(index==string.length()-1){
            subsequenceCharacter(string,array,0);
        }
        array[index]=false;
    }
    public static void subsequenceCharacter(String string,boolean array[],int index){
        if(index==string.length()){
            System.out.println();
            return;
        }
        if(array[index]==true){
            System.out.print(string.charAt(index));
        }
        subsequenceCharacter(string, array, index+1);
    }
    public static void main(String args[]){
        System.out.print("Enter a String : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        boolean array[]=new boolean[string.length()];
        System.out.println("The subsequences of the String "+string+" are ");
        subsequences(string,array,0);
        sc.close();
    }
}