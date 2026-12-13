class Solution {
    public boolean hasDuplicate(int[] nums) {
        int slow = 0;
        Arrays.sort(nums);

        for (int fast = 1; fast < nums.length; fast++) {
            if (nums[slow] == nums[fast]) {
                return true;
            } else {
                slow++;
            }
        }
        return false;
    }
}

/**
1. use the mechanism of List collection, and its methods.
2. iterate nums array and check if the element already contains in the List.
3. if so, then return true. if not, add it into the List and iterate next round.

---
1. use two pointers slow/fast.
2. one pointer for read, one for check.
*/