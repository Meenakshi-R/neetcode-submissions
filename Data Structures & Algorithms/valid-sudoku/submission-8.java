class Solution {
    public boolean isValidSudoku(char[][] board) {
        int rows = board.length, cols = board[0].length;
        Set<String> set = new HashSet<>();

        for (int i=0; i<rows; i++) {
            for (int j=0; j<cols; j++) {
                char ch = board[i][j];
            
                if (ch != '.') {
                    String key = "(" + ch + ")";
                    if (!set.add(i+key) || !set.add(key+j) || !set.add((i/3)+key+(j/3))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
