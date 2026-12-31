class Solution {
    public int[] findRedundantConnection(int[][] edges) {

        int[] parent = new int[edges.length + 1];
        List<int[]> redundant = new ArrayList<>();

        for (int i = 0; i < parent.length; i++){
            parent[i] = i;
        }

        for (int[] edge : edges){

            if (!merge(edge, parent)){
                redundant.add(edge);
            }

        }

        return redundant.get(redundant.size() - 1);

    }

    private int find(int node, int[] parent){

        if (parent[node] == node){
            return node;
        }

        return parent[node] = find(parent[node], parent);

    }

    private boolean merge(int[] edge, int[] parent){

        int parentA = find(edge[0], parent);
        int parentB = find(edge[1], parent);

        if (parentA == parentB){
            return false;
        }

        parent[parentB] = parentA;

        return true;

    }
}
