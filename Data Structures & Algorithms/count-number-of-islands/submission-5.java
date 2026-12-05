class Solution {
    public int numIslands(char[][] grid) {

        int islands = 0;
        

        for (int row = 0; row < grid.length; row++){

            for (int col = 0; col < grid[0].length; col++){

                if (grid[row][col] == '1'){

                    islands++;
                    dfs(grid, row, col);

                }

            }

        }

        return islands;
        
    }


    private void dfs(char[][] grid, int row, int col){

        int[][] dir = new int[][] {
            {1, 0},
            {-1, 0},
            {0, 1},
            {0, -1}
        };

        grid[row][col] = '0';

        for (int[] currDir : dir){

            int newRow = row + currDir[0];
            int newCol = col + currDir[1];

            if (newRow >= 0 && newRow < grid.length && newCol >= 0 && newCol < grid[0].length && grid[newRow][newCol] == '1'){

                dfs(grid, newRow, newCol);

            }

        }


    }
}
