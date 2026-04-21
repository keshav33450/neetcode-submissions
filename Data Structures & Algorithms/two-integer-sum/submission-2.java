class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Change <= to < here
        for (int i = 0; i < nums.length; i++) {
            // And change <= to < here
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[] { i, j };
                }
            }
        }
        return new int[] {}; 
    }
}