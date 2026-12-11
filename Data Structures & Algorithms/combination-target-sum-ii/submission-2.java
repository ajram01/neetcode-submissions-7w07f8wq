class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        List<List<Integer>> returnCombs = new ArrayList<>();
        List<Integer> currList = new ArrayList<>();
        Arrays.sort(candidates);

        dfs(candidates, target, returnCombs, 0, 0, currList);

        return returnCombs;

    }

    private void dfs(int[] candidates, int target, List<List<Integer>> returnCombs, int idx, int currTotal, List<Integer> currList){

        if (currTotal == target){
            returnCombs.add(new ArrayList<>(currList));
            return;
        }

        for (int i = idx; i < candidates.length; i++){

            if (i > idx && candidates[i] == candidates[i - 1]){
                continue;
            }

            if (currTotal + candidates[i] > target){
                break;
            }

            currList.add(candidates[i]);

            dfs(candidates, target, returnCombs, i + 1, currTotal + candidates[i], currList);

            currList.remove(currList.size() - 1);
        }

    }
}
