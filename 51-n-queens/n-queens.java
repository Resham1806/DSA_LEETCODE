class Solution {

    boolean[] col;
    boolean[] leftDiagonal;
    boolean[] rightDiagonal;

    public List<List<String>> solveNQueens(int n) {

        List<List<String>> ans = new ArrayList<>();

        col = new boolean[n];
        leftDiagonal = new boolean[2 * n - 1];
        rightDiagonal = new boolean[2 * n - 1];

        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        dfs(0, board, ans, n);

        return ans;
    }

    public void dfs(int row, char[][] board, List<List<String>> ans, int n) {

        if (row == n) {
            List<String> temp = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                temp.add(new String(board[i]));
            }

            ans.add(temp);
            return;
        }

        for (int c = 0; c < n; c++) {

            int left = row + c;
            int right = row - c + n - 1;

      
            if (!col[c] && !leftDiagonal[left] && !rightDiagonal[right]) {
               

           
            board[row][c] = 'Q';

            col[c] = true;
            leftDiagonal[left] = true;
            rightDiagonal[right] = true;

           
            dfs(row + 1, board, ans, n);

          
            board[row][c] = '.';

            col[c] = false;
            leftDiagonal[left] = false;
            rightDiagonal[right] = false;
            }
        }
    }
}