class Solution {
    public int coinChange(int[] coins, int amount) {

        if (coins == null) return -1;

        int total = dfs(coins, amount, 0, 0, coins.length - 1);

        return total < Integer.MAX_VALUE ? total : -1;
        
    }

    private int dfs(int[] coins, int amount, int currTotal, int currCoins, int coinPointer){

        if (currTotal == amount){
            return currCoins;
        }

        if (currTotal > amount || coinPointer < 0){
            return Integer.MAX_VALUE;
        }

        return Math.min(
            dfs(coins, amount, currTotal + coins[coinPointer], currCoins + 1, coinPointer), dfs(coins, amount, currTotal, currCoins, coinPointer - 1));

    }
}
