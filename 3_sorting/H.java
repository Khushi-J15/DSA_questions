// SUDOKU solver : number from 1 to 9: filled in rows and column uniquely
// i.e. in same row/column we can't have the no. twice
// in the 3 x 3 grid we can't have duplicates i.e. each number in the grid must be unique.

class H{

    public static boolean isSafe(int[][] board,int row,int col,int number){
        //column [we can't place number on this column]
        for(int i=0; i<board.length; i++){
            if(board[i][col] == number){
                return false;
            }
        }
        //row [since the same no that we wish to add is already present in that row .. so we cant add in that row ]
        for(int j=0; j<board.length; j++){
            if(board[row][j] == number){
                return false;
            }
        }

        int sr = 3 * (row/3); //starting row
        int sc = 3 * (col/3); // starting column
        for(int k=sr; k<sr+3; k++){
            for(int l=sc; l<sc+3; l++){ //i.e if the number is already present in the grid we can't add it twice
                if(board[k][l] == number){
                    return false;
                }
            }
        }
         return true;
    }

    public static boolean helper(int[][] board,int row,int col){
        if(row == board.length){ // means we have covered all rows and columns 
            return true;
        }

        int nrow = 0;
        int ncol = 0;

        if(col == board.length-1){ //means we are at last column
            nrow = row + 1;
            ncol = 0;
        } else{ // not at the last column
            nrow = row;
            ncol = col + 1;
        }

            if(board[row][col] != 0){ //means a number is already present in that position
                if(helper(board,nrow,ncol)){ // called helper for next position 
                    return true;
                }
            }    
            else{ //board[row][col] == "." //means position is not yet filled
                for(int i=1;i<=9;i++){ // numbers can be filled from 1-9
                    if(isSafe(board,row,col,i)){
                        board[row][col] = i;

                        if(helper(board,nrow,ncol))
                            return true;
                        else 
                            board[row][col] = 0;
                    }
                }
            }
        return false;

    }

    public static void solveSudoku(int[][] board){
        boolean bool = helper(board,0,0);
        System.out.println(bool);
    }

    public static void main(String[] args){
        int[][] board = { { 3, 0, 6, 5, 0, 8, 4, 0, 0 },
                         { 5, 2, 0, 0, 0, 0, 0, 0, 0 },
                         { 0, 8, 7, 0, 0, 0, 0, 3, 1 },
                         { 0, 0, 3, 0, 1, 0, 0, 8, 0 },
                         { 9, 0, 0, 8, 6, 3, 0, 0, 5 },
                         { 0, 5, 0, 0, 9, 0, 6, 0, 0 },
                         { 1, 3, 0, 0, 0, 0, 2, 5, 0 },
                         { 0, 0, 0, 0, 0, 0, 0, 7, 4 },
                         { 0, 0, 5, 2, 0, 6, 3, 0, 0 } };

        solveSudoku(board);
        for(int i=0; i<board.length; i++){
            for(int j =0; j<board.length; j++){
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
        // System.out.println(board);
    }
}

// true
// 3 1 6 5 7 8 4 9 2 
// 5 2 9 1 3 4 7 6 8 
// 4 8 7 6 2 9 5 3 1 
// 2 6 3 4 1 5 9 8 7 
// 9 7 4 8 6 3 1 2 5 
// 8 5 1 7 9 2 6 4 3 
// 1 3 8 9 4 7 2 5 6 
// 6 9 2 3 5 1 8 7 4 
// 7 4 5 2 8 6 3 1 9 