class Solution {
    public int lengthOfLIS(int[] nums) {

        int[][] memo = new int[nums.length][nums.length + 1];

        for (int[] row : memo){
            Arrays.fill(row, -1);
        }

        return dfs(nums, 0, -1, memo);
        
    }

    private int dfs(int[] nums, int selected, int prevSelected, int[][] memo){

        if (selected == nums.length){
            return 0;
        }

        if (memo[selected][prevSelected + 1] != -1){
            return memo[selected][prevSelected + 1];
        }

        // Skip current element
        int skip = dfs(nums, selected + 1, prevSelected, memo);

        // Choose current element
        int choose = 0;

        if (prevSelected == -1 || nums[selected] > nums[prevSelected]){
            choose = 1 + dfs(nums, selected + 1, selected, memo);
        }

        return memo[selected][prevSelected + 1] = Math.max(skip, choose);
    }
}
