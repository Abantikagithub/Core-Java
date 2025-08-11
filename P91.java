import java.util.*;

public class P91 {
    public static boolean map[]=new boolean[26];
    public static void removeDuplicates(String string,int index){
        if(index==string.length()){
            System.out.print("The required String is : ");
            for(int i=0;i<26;i++){
                if(map[i]){
                    System.out.print((char)('a'+i));
                }
            }
            return;
        }
        int mapIndex=string.charAt(index)-'a';
        map[mapIndex]=true;
        removeDuplicates(string,index+1);
    }
    public static void main(String args[]){
        System.out.print("Enter a String : ");
        Scanner sc=new Scanner(System.in);
        String string=sc.nextLine();
        for(int i=0;i<26;i++){
            map[i]=false;
        }
        removeDuplicates(string,0);
        sc.close();
    }
}