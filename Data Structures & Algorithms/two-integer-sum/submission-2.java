class Solution {
    public int[] twoSum(int[] nums, int target) {
        // key -> value
        // num -> index
        
        // example:
        // nums = [3,4,5,6] ; target. = 7
        // nums[0] = 3 -> 7 - 3 = 4 -> 4 exists on Map? No, save 3 and the index 0 on Map
        // nums[1] = 4 -> 7 - 4 = 3 -> 3 exists on Map? Yes, return the index of 3 from Map and current position i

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
