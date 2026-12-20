class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum < target) {
                left++;
            } else if (sum > target) {
                right--;
            } else {
                left += 1;
                right += 1;
                return new int[]{left, right};
            }
        }
        return new int[2];
    }
}

/**
Cause nums is sorted, so i can use two pointers oppositely. That can scan the elements inline so that make sure we only use O(1) addtional space.
*/