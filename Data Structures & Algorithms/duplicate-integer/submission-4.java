class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> temp = new HashSet<>();
        for (int n : nums) {
            if (!temp.add(n)) {
                return true;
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
3. but need to sort, so the time complexity would be not better the natural collect methods.

---
1. Use Set for optimizing the List.
*/