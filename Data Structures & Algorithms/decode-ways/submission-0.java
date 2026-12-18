class Solution {
    public int numDecodings(String s) {

        int[] memo = new int[s.length()];
        Arrays.fill(memo, -1);

        return dfs(s, 0, memo);
        
    }

    private int dfs(String s, int index, int[] memo){

        if (index == s.length()){
            return 1;
        }
        if (s.charAt(index) == '0'){
            return 0;
        }

        if (memo[index] != -1){
            return memo[index];
        }

        int ways = dfs(s, index + 1, memo);

        if (index + 1 < s.length()){

            int num = Integer.parseInt(s.substring(index, index + 2));

            if (num <= 26){
                ways += dfs(s, index + 2, memo);
            }
        }

        return memo[index] = ways;
    }

    // Time complexity: O(n) as do constant time at each recursive call of dfs, ensuring its a valid number and adding that to our memo if not present. Our memo array prevents this from becoming O(n^2)
    // Space complexity: O(n) our memo index is the same size as the input String, reducing the call stack and averaging to O(n) space.

}
