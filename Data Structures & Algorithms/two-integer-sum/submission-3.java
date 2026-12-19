class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> storage = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (storage.containsKey(diff)) {
                return new int[]{storage.get(diff), i};
            }
            storage.put(nums[i], i);
        }
        return new int[2];
    }
}

/**
Using a for loop to iterate the nums array
Get the diff by using target to subtract current element
check if the diff is exist into the map
if not existing then put the nums[i] into the map
if yes return the result
*/