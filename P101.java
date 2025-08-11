import java.util.*;

public class P101 {
    public static int path;
    public static void paths(String string,String newString,int index,HashSet<String>set){
        if(string.length()==0){
            if(set.contains(newString)){}
            else{
                set.add(newString);
                System.out.println(newString);
                path++;
            }
            return;
        }
        if(index==string.length()){
            return;
        }
        paths(string,newString,index+1,set);
        newString=newString+string.charAt(index);
        paths(string.substring(0,index)+string.substring(index+1),newString,0,set);
    }
    public static void main(String args[]){
        System.out.print("For Coordinates of final point\nEnter value of x : ");
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        System.out.print("Enter value of y : ");
        int y=sc.nextInt();
        String string="";
        for(int i=0;i<x;i++){
            string=string+"r";
        }
        for(int i=0;i<y;i++){
            string=string+"u";
        }
        HashSet<String>set=new HashSet<>();
        System.out.println("The paths are (u-> move 1 unit along y-axis & r-> move 1 unit along x-axis)");
        paths(string,"",0,set);
        System.out.print("Total number of paths are ");
        System.out.println(path);
        sc.close();
    }
}