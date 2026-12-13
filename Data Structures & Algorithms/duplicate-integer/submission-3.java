class Solution {
    public boolean hasDuplicate(int[] nums) {
        List<Integer> temp = new ArrayList<>();
        for (int n : nums) {
            if (temp.contains(n)) {
                return true;
            } else {
                temp.add(n);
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