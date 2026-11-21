class Solution {
    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> permutations = new ArrayList<>();
        permutations.add(new ArrayList<Integer>());

        for (int num : nums){
            List<List<Integer>> new_perms = new ArrayList<>();
            for (List<Integer> perm : permutations){
                for (int i = 0; i <= perm.size(); i++){
                    List<Integer> permCopy = new ArrayList<>(perm);
                    permCopy.add(i, num);
                    new_perms.add(permCopy);
                }
            }
            permutations = new_perms;
        }

        return permutations;
        
        
    }
}
