class Solution {
    public int[] getConcatenation(int[] nums) {
        int len = nums.length; // 4
        int[] ans = new int[len * 2];

        for (int i = 0; i < (len * 2); i++) {
            int j = i;
            if (i >= len) {
                j = i - len;
            }
            ans[i] = nums[j];
        }
        return ans;
    }
}

/*
1. we need to init an ans array for 2 * nums' length
2. for loop twice to write nums elements into ans array
*/