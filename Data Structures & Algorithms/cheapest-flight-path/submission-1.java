class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        
        int[][] memo = new int[n][k + 2];
        Map<Integer, List<int[]>> adjFlights = new HashMap<>();

        for (int[] row : memo){
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        for (int[] flight : flights){

            adjFlights.computeIfAbsent(flight[0], city -> new ArrayList<>()).add(flight);

        }

        int total = dfs(src, dst, k, 0, 0, memo, adjFlights);

        return total == Integer.MAX_VALUE ? -1 : total;

    }

    private int dfs(int start, int dst, int k, int currTotal, int totalFlights, int[][] memo, Map<Integer, List<int[]>> adjFlights){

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

        List<int[]> flights = adjFlights.get(start);

        if (flights == null) return Integer.MAX_VALUE;

        for (int[] flight : flights){

            minCost = Math.min(minCost, dfs(flight[1], dst, k, currTotal + flight[2], totalFlights + 1, memo, adjFlights));

        }

        return minCost;

    }

}
