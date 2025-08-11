import java.util.*;

public class P119 {
    public static void safePositions(boolean chess[][],int x,int y,int n){
        for(int i=0;i<n;i++){
            chess[y][i]=chess[i][x]=true;
        }
        // for(int i=0)
    }
    public static void main(String args[]){
        System.out.print("For N x N chessboard and N queens\nEnter value of N : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean chess[][]=new boolean[n][n];
        safePositions(chess,0,0,n);
        sc.close();
    }
}