class Solution {
    private boolean isSafe(int row ,int col, char[][] board, int n){
        int checkRow = row;
        int checkCol = col;

        while(row >= 0 && col >= 0){
            if(board[row][col] == 'Q'){
                return false;
            }

            row--;
            col--;
        }

        row = checkRow;
        col = checkCol;

        while(col >= 0){
            if(board[row][col] == 'Q'){
                return false;
            }
            col--;
        }

        col = checkCol;

        while(row < n && col >= 0){
            if(board[row][col] == 'Q'){
                return false;
            }
            row++;
            col--;
        }
        return true;
    }

    private void solve(int col, char[][] board, List<List<String>> answer, int n){
        if(col == n){
            List<String> current = new ArrayList<>();

            for(char[] currentValue : board){
                current.add(new String(currentValue));
            }

            answer.add(current);
            return;
        }

        for(int row = 0; row < n; row++){
            if(isSafe(row,col,board,n)){
                board[row][col] = 'Q';
                solve(col+1, board, answer, n);
                board[row][col] = '.';
            }
        }
    }

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> answer = new ArrayList<>();
        
        char[][] board = new char[n][n];
        for (int row = 0; row < n; row++) {
            Arrays.fill(board[row], '.');
        }

        solve(0, board, answer, n);
        return answer;
    }
}