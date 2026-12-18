class Solution {
    public boolean isValidSudoku(char[][] board) {
        int r = board.length;
        int c = board[0].length;
        for(int i = 0; i < r; i++){
            Set<Character> set = new HashSet<>();
            for(int j = 0; j < c; j++){
                char cur = board[i][j];
                if(cur == '.') continue;
                if(set.contains(cur)) return false;
                set.add(cur);
            }
        }

        for(int j = 0; j < c; j++){
            Set<Character> set = new HashSet<>();
            for(int i = 0; i < r; i++){
                char cur = board[i][j];
                if(cur == '.') continue;
                if(set.contains(cur)) return false;
                set.add(cur);
            }
        }
        for(int boxRow = 0; boxRow < 3; boxRow++){
            for(int boxCol = 0; boxCol < 3; boxCol++){
                Set<Character> set = new HashSet<>();
                for(int i = 0; i < 3; i++){
                    for(int j = 0; j < 3; j++){
                        char cur = board[boxRow * 3 + i][boxCol * 3 + j];
                        if(cur == '.') continue;
                        if(set.contains(cur)) return false;
                        set.add(cur);
                    }
                }
            }
        }
        return true;
    }
}
