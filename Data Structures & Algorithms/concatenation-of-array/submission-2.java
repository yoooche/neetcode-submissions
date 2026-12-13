class Solution {
    public int[] getConcatenation(int[] nums) {
        int len = nums.length; // 4
        int[] ans = new int[len * 2];

        System.arraycopy(nums, 0, ans, 0, len);
        System.arraycopy(nums, 0, ans, len, len);
        return ans;
    }
}

/*
1. we need to init an ans array for 2 * nums' length
2. for loop twice to write nums elements into ans array
*/