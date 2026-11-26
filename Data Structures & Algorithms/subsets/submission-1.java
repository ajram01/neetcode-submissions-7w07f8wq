class Solution {
    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> sets = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), sets);
        return sets;
        
    }

    private void backtrack(int[] nums, int index, List<Integer> curr, List<List<Integer>> sets){

        if (index == nums.length){
            List<Integer> copy = new ArrayList<>(curr);
            sets.add(copy);
            return;
        }

        curr.add(nums[index]);
        backtrack(nums, index + 1, curr, sets);

        curr.remove(curr.size() - 1);
        backtrack(nums, index + 1, curr, sets);

    }
}
