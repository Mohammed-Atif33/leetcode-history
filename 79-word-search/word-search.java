class Solution {
    private boolean search(int row, int col, int k, char[][] board, String word){
        int rows = board.length;
        int cols = board[0].length;

        if(k == word.length()){
            return true;
        }

        if(row < 0 || col < 0 || row >= rows || col >= cols){
            return false;
        }

        if(board[row][col] != word.charAt(k)){
            return false;
        }

        char ch = board[row][col];
        board[row][col] = '#';

        boolean op1 = search(row+1,col,k+1,board,word);
        boolean op2 = search(row-1,col,k+1,board,word);
        boolean op3 = search(row,col+1,k+1,board,word);
        boolean op4 = search(row,col-1,k+1,board,word);

        board[row][col] = ch;

        return op1 || op2 || op3 || op4; 
    }

    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;

        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                if(search(i,j,0,board,word)){
                    return true;
                }
            }
        }
        return false;
    }
}