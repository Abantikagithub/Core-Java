import java.util.*;

public class P121 {
    public static void main(String args[]){
        System.out.print("Enter 1st String : ");
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.print("Enter 2nd String : ");
        String t=sc.nextLine();
        String _s="",_t="";
        for(int i='a';i<'z';i++){
            for(int j=0;j<s.length();j++){
                if(i==s.charAt(j)){
                    _s=_s+s.charAt(j);
                }
            }
        }
        for(int i='a';i<'z';i++){
            for(int j=0;j<t.length();j++){
                if(i==t.charAt(j)){
                    _t=_t+t.charAt(j);
                }
            }
        }
        if(_s.equals(_t)){
            System.out.println(t+" is an anagram of "+s);
        }else{
            System.out.println(t+" is not an anagram of "+s);
        }
        sc.close();
    }
}