class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        
        int[][] memo = new int[n][k + 2];

        for (int[] row : memo){
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        int total = dfs(src, dst, k, flights, 0, 0, memo);

        return total == Integer.MAX_VALUE ? -1 : total;

    }

    public int dfs(int start, int dst, int k, int[][] flights, int currTotal, int totalFlights, int[][] memo){

        if (memo[start][totalFlights] <= currTotal){
            return Integer.MAX_VALUE;
        }

        memo[start][totalFlights] = currTotal;

        if (start == dst){
            return currTotal;
        }
        if (totalFlights == k + 1){
            return Integer.MAX_VALUE;
        }

        int minCost = Integer.MAX_VALUE;

        for (int[] flight : flights){

            if (flight[0] == start){
                minCost = Math.min(minCost, dfs(flight[1], dst, k, flights, currTotal + flight[2], totalFlights + 1, memo));
            }

        }

        return minCost;

    }

}
