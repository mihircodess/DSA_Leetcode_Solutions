class Solution {

    private void helper(int[] nums, int idx, List<Integer> current, List<List<Integer>> result){

        int n = nums.length;

        // Base case
        if(idx == n){
            result.add(new ArrayList<>(current));
            return;
        }

        // Task - Take / Not Take

        // Take
        current.add(nums[idx]);
        // Recursive call
        helper(nums, idx + 1, current, result);

        // Not Take
        current.remove(current.size() - 1);
        // Recursive Call
        helper(nums, idx + 1, current, result);
    }

    public List<List<Integer>> subsets(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        helper(nums, 0, current, result);

        return result;
    }
}