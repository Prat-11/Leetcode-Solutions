class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];

        for (char[] row : board) {
            Arrays.fill(row, '.');
        }

        solve(board, 0, ans);
        return ans;
    }

    void solve(char[][] board, int row, List<List<String>> ans) {
        int n = board.length;

        if (row == n) {
            List<String> list = new ArrayList<>();

            for (char[] arr : board) {
                list.add(new String(arr));
            }

            ans.add(list);
            return;
        }

        for (int col = 0; col < n; col++) {
            if (isSafe(board, row, col)) {
                board[row][col] = 'Q';

                solve(board, row + 1, ans);

                board[row][col] = '.';
            }
        }
    }

    boolean isSafe(char[][] board, int row, int col) {
        int n = board.length;
        for (int i = row - 1; i >= 0; i--) {
            if (board[i][col] == 'Q')
                return false;
        }
        for (int i = row - 1, j = col - 1; 
             i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q')
                return false;
        }
        for (int i = row - 1, j = col + 1; 
             i >= 0 && j < n; i--, j++) {
            if (board[i][j] == 'Q')
                return false;
        }

        return true;
    }
}