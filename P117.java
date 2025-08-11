import java.util.*;

public class P117 {
    public static void safeQueens(int n,boolean board[][]){
        for(int x=0;x<n;x++){
            for(int y=0;y<n;y++){
                //System.out.println("\nIf");
                safePositions(board,y,x,n,0);
                cleanBoard(n,board);
            }
        }
    }
    public static void cleanBoard(int n,boolean board[][]){
        for(int x=0;x<n;x++){
            for(int y=0;y<n;y++){
                board[x][y]=false;
            }
        }
    }
    public static void safePositions(boolean board[][],int i,int j,int n,int Q_no){
        if(Q_no==n-1){
            int q=0;
            for(int x=0;x<n;x++){
                for(int y=0;y<n;y++){
                    if(board[y][x]==false){
                        q++;
                        System.out.println("Queen "+q+" is at position "+x+" , "+y);
                    }
                }
            }
            return;
        }
       // System.out.println("Queen "+(Q_no+1)+" is at position "+(i+1)+" , "+(j+1));
        for(int x=0;x<n;x++){
            board[j][x]=true;
        }
        for(int y=0;y<n;y++){
            board[y][i]=true;
        }
        for(int x=i,y=j;x<n&&y<n;x++,y++){
            board[y][x]=true;
        }
        for(int x=i,y=j;x<n&&y>=0;x++,y--){
            board[y][x]=true;
        }
        for(int x=i,y=j;x>=0&&y<n;x--,y++){
            board[y][x]=true;
        }
        for(int x=i,y=j;x>=0&&y>=0;x--,y--){
            board[y][x]=true;
        }
        for(int x=0;x<n;x++){
            for(int y=0;y<n;y++){
                if(board[y][x]==false){
                    safePositions(board,x,y,n,Q_no+1);
                    break;
                }
            }
        }
    }
    public static void main(String args[]){
        System.out.print("Enter number of Queens in the chess board : ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean board[][]=new boolean[n][n];
        safeQueens(n,board);
        sc.close();
    }
}