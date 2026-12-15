class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {

        Map<Integer, List<int[]>> adjFlights = new HashMap<>();
        int[][] memo = new int[n][k + 2];

        for (int[] flight : flights){

            adjFlights.computeIfAbsent(flight[0], i -> new ArrayList<>()).add(flight);

        }

        for (int[] curr : memo){

            Arrays.fill(curr, Integer.MAX_VALUE);

        }

        int total = dfs(adjFlights, memo, src, dst, k, 0, 0);

        return total < Integer.MAX_VALUE ? total : -1;

    }

    private int dfs(Map<Integer, List<int[]>> adjFlights, int[][] memo, int src, int dst, int k, int currTotal, int flightsTaken){

        if (currTotal >= memo[src][flightsTaken]){
            return Integer.MAX_VALUE;
        }

        memo[src][flightsTaken] = currTotal;

        if (src == dst){
            return currTotal;
        }

        if (flightsTaken >= k + 1){
            return Integer.MAX_VALUE;
        }

        int minTotal = Integer.MAX_VALUE;

        List<int[]> flights = adjFlights.get(src);

        if (flights == null) return Integer.MAX_VALUE;

        for (int[] flight : flights){

            minTotal = Math.min(minTotal, dfs(adjFlights, memo, flight[1], dst, k, currTotal + flight[2], flightsTaken + 1));

        }

        return minTotal;

    }
}
