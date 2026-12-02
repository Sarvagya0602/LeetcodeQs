
class Solution {
    static void drown(char[][] board, int i, int j, int m, int n) {
        
        if (i + 1 < m && board[i + 1][j] == 'X') {
            while (i < m && board[i][j] == 'X') {
                board[i++][j] = '.';
            }
        }
        else {
            while (j < n && board[i][j] == 'X') {
                board[i][j++] = '.';
            }
        }
    }

    public int countBattleships(char[][] board) {
        int m = board.length, n = board[0].length, result = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 'X') {
                    result++;
                    drown(board, i, j, m, n);
                }
            }
        }

        return result;
    }
}
