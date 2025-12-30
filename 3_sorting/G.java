// N queen problem
// Queen can cut another chess-piece in all 8 directions
// therefore at every-level of adding queen in column we must see that is it safe to add queen at that position..
//if not then backtrack to find another solution.
import java.util.ArrayList;
import java.util.List;

class G{
    // is it safe to add queen in that block of chess board
    public static boolean isSafe(int row,int col,char[][] board){
        // horizontal   { iterate through columns} checks left and right 
        //we can't add queen in that horizontal line as 1 Queen is already present there.
        for(int j=0; j<board.length; j++){
            if(board[row][j] == 'Q'){
                return false;
            }
        }

        // vertical { iterate through rows } checks up and down
        // we can't add queen in that vertical line as 1 Queen is already present there
        // while traversing through all rows if we find queen in one of the row then we can't add another queen in that vertical line..
        for(int i =0; i<board.length; i++){
            if(board[i][col]=='Q'){
                return false;
            }
        }

        //upper-left
        int r = row;
        for(int c=col; c>=0 && r>=0; r--,c--){
            if(board[r][c] == 'Q'){
                return false;
            }
        }

        // upper-right
        r = row;
        for(int c=col; c<board.length && r>=0; r--,c++){
            if(board[r][c] == 'Q'){
                return false;
            }
        }

        // lower- left
        r = row;
        for(int c=col; c>=0 && r<board.length; r++,c--){
            if(board[r][c] == 'Q'){
                return false;
            }
        }

        //lower- right
        r = row;
        for(int c=col; c<board.length && r<board.length; c++,r++){
            if(board[r][c] == 'Q'){
                return false;
            }
        }

        return true; // means we can safely add another queen in next column after checking all possible hittings by prev column queen.. 
    }

    public static void saveBoard(char[][] board,List<List<String>> allBoards){
        String row = "";
        List<String> newBoard = new ArrayList<>();

        for(int i=0; i<board.length; i++){
            row = "";
            for(int j=0; j<board[0].length; j++){
                if(board[i][j] == 'Q'){
                    row += 'Q';
                }
                else{
                    row += '.';
                }
            }
            newBoard.add(row); // newBoard is a single list in which we add 4 strings 
                               // and there are two single list which further gets added to allBoard.. 
        }
        allBoards.add(newBoard); // allBoard is whole [outer] list

    }

    public static void helper(char[][] board,List<List<String>> allBoards,int col){
        if(col == board.length){
            saveBoard(board,allBoards);
            return;
        }

        for(int row=0; row<board.length; row++){
            if(isSafe(row,col,board)){ 
                board[row][col] = 'Q';
                helper(board,allBoards,col+1); // helper called for next level[column]..recursively
                board[row][col] = '.';
            }
        }
    } 

    static List<List<String>> solveQueens(int n){
        List<List<String>> allBoards = new ArrayList<>();
        char[][] board = new char[n][n];
        helper(board,allBoards,0);
        return allBoards;
    } 

    public static void main(String[] args){
       int n = 4; // 4 Queens  
       //List of Lists....
       List<List<String>> list = solveQueens(n);
       System.out.println(list);
    }
}

// [[..Q., Q..., ...Q, .Q..], [.Q.., ...Q, Q..., ..Q.]]