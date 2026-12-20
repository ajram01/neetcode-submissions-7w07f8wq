class Solution {
    public int lengthOfLIS(int[] nums) {

        int[][] memo = new int[nums.length][nums.length + 1];
        
        for (int[] row : memo){
            Arrays.fill(row, -1);
        }

        return dfs(0, -1, nums, memo);

    }

    private int dfs(int currIndex, int prevSelected, int[] nums, int[][] memo){

        if (currIndex == nums.length){
            return 0;
        }

        if (memo[currIndex][prevSelected + 1] != -1){
            return memo[currIndex][prevSelected + 1];
        }

        // skip
        int skip = dfs(currIndex + 1, prevSelected, nums, memo);
        int choose = 0;

        // choose
        if (prevSelected == -1 || nums[prevSelected] < nums[currIndex]){
            choose = 1 + dfs(currIndex + 1, currIndex, nums, memo);
        }

        return memo[currIndex][prevSelected + 1] = Math.max(skip, choose);

    }
}
