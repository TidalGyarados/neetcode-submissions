class Solution {
        private int rows, cols;
    private boolean[][] visited;
    public boolean exist(char[][] board, String word) {
        rows = board.length;
        cols = board[0].length;
        visited = new boolean[rows][cols];
        for(int i=0; i < rows; i++) {
            for(int j=0; j < cols; j++) {
                if(dfs(board, word, i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int r, int c, int pos) {
        if(pos == word.length()) {
            return true;
        }
        if (r < 0 || r >= rows || c < 0 || c >= cols || word.charAt(pos) != board[r][c] || visited[r][c]) {
            return false;
        }
        visited[r][c] = true;
        boolean result = dfs(board, word, r+1, c, pos+1) || dfs(board, word, r-1, c, pos+1) || dfs(board, word, r, c+1, pos+1) || dfs(board, word, r, c-1, pos+1);
        visited[r][c] = false;
        return result;
    }
}
