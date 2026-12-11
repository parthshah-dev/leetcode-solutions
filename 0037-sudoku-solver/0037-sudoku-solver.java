class Solution {
    public boolean isValid(char[][] board, int row, int col, int num){
        char target = (char) (num + '0');

        //check row
        for(int i=0; i<board[0].length; i++){
            if(board[row][i] == target){
                return false;
            }
        }

        //check col
        for(int i=0; i<board.length; i++){
            if(board[i][col] == target){
                return false;
            }
        }

        // Check 3x3 grid
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;
        for (int r = startRow; r < startRow + 3; r++) {
            for (int c = startCol; c < startCol + 3; c++) {
                if (board[r][c] == target) {
                    return false;
                }
            }
        }

        return true;
    }
    public boolean solve(char[][]board, int row, int col){
        if(col == board[0].length){
            return solve(board, row+1, 0);
        }
        if(row == board.length){
            return true;
        }

        if(board[row][col] != '.'){
            return solve(board, row, col+1);
        }else{
            for(int i=1; i<=9; i++){
                if(isValid(board, row, col, i)){
                    board[row][col] = (char) (i + '0');
                    if(solve(board, row, col+1)){
                        return true;
                    }
                    board[row][col] = '.';
                }
            }
        }
        return false;
    }
    public void solveSudoku(char[][] board) {
        solve(board, 0, 0);
    }
}