class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> numsMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            if (numsMap.containsKey(diff)) {
                int idx = numsMap.get(diff);
                return new int[]{idx, i};
            }
            numsMap.put(nums[i], i);
        }
        return new int[2];
    }
}

/**
we can see the examples are sorted already, but not sure so we can't assume it.
init two pointers from opposite, combine two of elements together.
if this result greater than target, then move right pointer one step to left.
if opposite then move left to right.
return the indices of two elements.

=> it didn't work when input [-1,-2,-3,-4,-5]

so i want to change the stratgy to prefix sum + hash table
*/