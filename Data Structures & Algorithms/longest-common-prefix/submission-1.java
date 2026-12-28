class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder sb = new StringBuilder();
        int minLen = Integer.MAX_VALUE;

        for (String str : strs) {
            minLen = Math.min(minLen, str.length());
        }

        for (int i = 0; i < minLen; i++) {
            char c = strs[0].charAt(i); // first char of first element
            for (int j = 1; j < strs.length; j++) {
                if (strs[j].charAt(i) != c) {
                    return sb.toString();
                }
            }
            sb.append(c);
        }

        return sb.toString();
    }
}

/**
1. Because the result is string which append by the prefix. It's sure about we can use the StringBuilder as a storage.

2. We need to interate the other elements to match the chars. So we need to make sure the index would not be out of bound. We should get the minimun length among this String[].

3. Use the first string element as a benchmark, iterate it minLen times for get the chars to compare.

4. Second loop is for accessing rest of elements. If the char doesn't match with the char of first then return sb. Otherwise, append it.
*/