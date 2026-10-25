class Solution {

     int[][] directions = {{0,1}, {0,-1}, {1,0}, {-1,0}}; // right, left, down, up

    public boolean exist(char[][] board, String word) {
        int row = board.length;
        int col = board[0].length;

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (board[i][j] == word.charAt(0)) {
                    if (solve(board, i, j, word, 0)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

      boolean solve(char[][] board, int i, int j, String word, int index) {
        if (index == word.length()) return true;

        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length) return false;

        if (board[i][j] != word.charAt(index)) return false;

        if (board[i][j] == '@') return false;  // ❗️Fixed: complete character literal

        char temp = board[i][j];
        board[i][j] = '@'; // mark as visited

        for (int dir = 0; dir < directions.length; dir++) {
            int newI = i + directions[dir][0];
            int newJ = j + directions[dir][1];
            if (solve(board, newI, newJ, word, index + 1)) {
                return true;
            }
        }

        board[i][j] = temp; // backtrack
        return false;
    }
}
