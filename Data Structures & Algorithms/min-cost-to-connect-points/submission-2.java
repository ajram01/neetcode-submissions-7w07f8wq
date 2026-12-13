class Solution {
    public int minCostConnectPoints(int[][] points) {

        int n = points.length;
        int totalWeight = 0;
        boolean[] visited = new boolean[points.length];
        visited[0] = true;

        for (int i = 1; i < n; i++){

            int smallestWeight = Integer.MAX_VALUE;
            int connectedPoint = -1;

            for (int j = 0; j < n; j++){

                if (!visited[j]) continue;

                for (int k = 0; k < n; k++){

                    if (visited[k]) continue;

                    int distance = Math.abs(
                        (points[j][0] - points[k][0])) + 
                        (Math.abs(points[j][1] - points[k][1]));

                    if (distance < smallestWeight){
                        connectedPoint = k;
                        smallestWeight = distance;
                    }

                }
            }

            totalWeight += smallestWeight;
            visited[connectedPoint] = true;

        }

        return totalWeight;
        
    }
}
