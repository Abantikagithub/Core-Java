import java.util.*;

public class P92 {
    public static boolean map[]=new boolean[26];
    public static void removeDuplicates(String string,int index,String newString){
        if(index==string.length()){
            System.out.println("The required String is : "+newString);
            return;
        }
        int mapIndex=string.charAt(index)-'a';
        if(map[mapIndex]){}
        else{
            newString=newString+string.charAt(index);
            map[mapIndex]=true;
        }
        removeDuplicates(string,index+1,newString);
    }
    public static void main(String args[]){
        System.out.print("Enter a String : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        for(int i=0;i<26;i++){
            map[i]=false;
        }
        removeDuplicates(string,0,"");
        sc.close();
    }
}