import java.util.*;

public class P47 {
    public static void main(String args[]){
        System.out.print("For 2D array\nEnter no. of rows : ");
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt();
        System.out.print("Enter no. of columns : ");
        int n=sc.nextInt();
        int array[][]=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print("Enter element ("+i+","+j+") : ");
                array[i][j]=sc.nextInt();
            }
        }
        System.out.println("The 2D array is\n");
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(array[i][j]+"\t");
            }
            System.out.println();
        }
        sc.close();
    }
}
