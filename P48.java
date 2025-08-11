import java.util.*;

public class P48 {
    public static void main(String args[]){
        System.out.print("For 2D array\nEnter no. of rows : ");
        Scanner sc=new Scanner(System.in);
        int rows=sc.nextInt();
        System.out.print("Enter no. of columns : ");
        int columns=sc.nextInt();
        int array[][]=new int[rows][columns];
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                System.out.print("Enter element ("+i+","+j+") : ");
                array[i][j]=sc.nextInt();
            }
        }
        System.out.println("\nThe 2D array is\n");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                System.out.print(array[i][j]+"\t");
            }
            System.out.println();
        }
        System.out.print("Enter the element whose indices you what : ");
        int x=sc.nextInt();
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                if(array[i][j]==x){
                    System.out.println(x+" is found at ("+i+","+j+")");
                    break;
                }
            }
        }
        sc.close();
    }
}
