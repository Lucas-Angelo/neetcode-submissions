class Solution {
    public int[] twoSum(int[] nums, int target) {
        // nums = [3,4,5,6], target = 7

        // key -> value
        // 4 -> 0 (index 0 = 3)
        // key = target - current = 7 - 3 = 4
        // find 4, if exits = position 0 and 1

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
