class Solution {
    public int[] twoSum(int[] nums, int target) {
        var indexMap = new HashMap<Integer, Integer>();

        for (int i = 0; i < nums.length; i++) {
            var diff = target - nums[i]; 
            if (indexMap.containsKey(diff)) {
                return new int[]{indexMap.get(diff), i};
            }
            indexMap.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }
}
