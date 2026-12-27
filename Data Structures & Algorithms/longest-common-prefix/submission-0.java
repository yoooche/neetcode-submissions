class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder sb = new StringBuilder();
        int minLen = Integer.MAX_VALUE;

        for (String str : strs) {
            minLen = Math.min(str.length(), minLen);
        }
        
        for (int i = 0; i < minLen; i++) {
            char c = strs[0].charAt(i);
            for (int j = 0; j < strs.length; j++) {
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

Need to collect the chars one by one and use the StringBuffer or StringBuilder to store them.
*/