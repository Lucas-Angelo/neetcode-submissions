class Solution {
    public boolean hasDuplicate(int[] nums) {
        var result = false;
        var map = new HashMap<Integer, Boolean>();

        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                result = true;
                break;
            }
            map.put(nums[i], true);
        }

        return result;
    }
}