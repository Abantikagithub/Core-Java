import java.util.*;

public class P120 {
    public static void main(String args[]){
        System.out.print("Enter length of an array : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int array[]=new int[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter element "+(i+1)+" : ");
            array[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                if(array[i]>array[j]){
                    int temp=array[i];
                    array[i]=array[j];
                    array[j]=temp;
                }
            }
        }
        int k=1,l=0;
        for(int i=0;i<n-1;i++){
            if(array[i+1]==array[i]+1){
                k++;
            }else{
                if(k>l){
                    l=k;
                }
                k=1;
            }
        }
        System.out.print("Longest consecutive sequence = ");
        if(k>l){
            System.out.print(k);
        }else{
            System.out.print(l);
        }
        sc.close();
    }
}