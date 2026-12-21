class Solution {
    public boolean isValidSudoku(char[][] board) {
        return isValid(board,0,0);
    }

    boolean isValid(char[][] board,int r,int c){
        if(r==board.length-1 && c==board[0].length-1){
            if(board[r][c]=='.') return true;
            return isSafe(board,r,c);
        }

        if(c==board[0].length) return isValid(board,r+1,0);
   if(board[r][c]=='.') return isValid(board,r,c+1);
        if(!isSafe(board,r,c)) {
            return false;
        }
        return isValid(board,r,c+1);
    }

    boolean isSafe(char[][] board,int r,int c){
        for(int i=0;i<board.length;i++){
            if(i!=r && board[i][c]==board[r][c]) return false;
        }
         for(int i=0;i<board[0].length;i++){
            if(i!=c && board[r][i]==board[r][c]) return false;
        }
        for(int i=0;i<9;i++){
            int row=3*(r/3) + i/3;
            int col=3*(c/3)+i%3;
            if(row!=r && col!=c && board[row][col]==board[r][c]) return false;
        }

        return true;
    }
}
