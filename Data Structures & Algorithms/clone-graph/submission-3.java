/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {

        if (node == null) return null;
        Map<Node, Node> copies = new HashMap<>();

        return dfs(node, copies);
        
    }

    private Node dfs(Node node, Map<Node, Node> copies){

        if (copies.containsKey(node)){
            return copies.get(node);
        }

        Node copy = new Node(node.val);

        copies.put(node, copy);

        for (Node neighbor : node.neighbors){

            copy.neighbors.add(dfs(neighbor, copies));

        }

        return copy;

    }

    // Time Complexity: O(V + E) We traverse each node and its neighbors

    // Space Complexity: O(V + E)
}