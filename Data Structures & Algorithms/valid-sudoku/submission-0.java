class Solution {
    public boolean isValidSudoku(char[][] board) {
        // don't want duplicates in rows or a 9 x 9 grid
            // HashSets per column, row and box
            // what about bit flagging
        // brute force: check everything
        int[] rows = new int[9];
        int[] cols = new int[9];
        int[] boxes = new int[9];

        for(int r = 0; r < 9; r++){
            for(int c = 0; c < 9; c++){
                if(board[r][c] == '.') continue; // if empty, continue

                int val = board[r][c] - '1';

                if((rows[r] & (1 << val)) > 0 || (cols[c] & (1 << val)) > 0 ||
                (boxes[(r/3) * 3 + (c/3)] & (1 << val)) > 0){
                    return false;
                }

                rows[r] |= (1 << val);
                cols[c] |= (1 << val);
                boxes[ (r/3) * 3 + (c/3)] |= (1 << val);
            }
        }
        return true;
    }
}
