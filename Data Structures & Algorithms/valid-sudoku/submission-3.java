class Solution {
    public boolean isValidSudoku(char[][] board) {
        List<Set<Character>> rows = new ArrayList<>();
        List<Set<Character>> cols = new ArrayList<>();
        List<Set<Character>> boxes = new ArrayList<>();

        for (int i = 0; i < 9; i++) {
            rows.add(new HashSet<>());
            cols.add(new HashSet<>());
            boxes.add(new HashSet<>());
        }

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char cell = board[r][c];
                if (cell == '.') {
                    continue;
                }
                int b = (r / 3) * 3 + (c / 3);
                if (rows.get(r).contains(cell) 
                    || cols.get(c).contains(cell) 
                    || boxes.get(b).contains(cell)) {
                    return false;
                }
                rows.get(r).add(cell);
                cols.get(c).add(cell);
                boxes.get(b).add(cell);
            }
        }

        return true;
    }
}
