class Solution {
    public boolean exist(char[][] board, String word) {

        for (int row = 0; row < board.length; row++){

            for (int col = 0; col < board[0].length; col++){

                if (board[row][col] == word.charAt(0)){

                    if (stringSearch(row, col, word, board, 0)){
                        return true;
                    }

                }

            }

        }

        return false;
        
    }

    private boolean stringSearch(int row, int col, String word, char[][] board, int currIndex){

        if (currIndex == word.length()){
            return true;
        }

        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length || board[row][col] != word.charAt(currIndex)){
            return false;
        }

        char original = board[row][col];
        board[row][col] = '#';
        currIndex++;

        boolean found = stringSearch(row - 1, col, word, board, currIndex) ||
                        stringSearch(row + 1, col, word, board, currIndex) || 
                        stringSearch(row, col - 1, word, board, currIndex) ||
                        stringSearch(row, col + 1, word, board, currIndex);

        board[row][col] = original;

        return found;

    }
}
