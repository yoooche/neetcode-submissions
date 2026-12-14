class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        int[] counterS = new int[26];
        int[] counterT = new int[26];

        for (char c : s.toCharArray()) {
            counterS[c - 'a']++;
        }

        for (char c : t.toCharArray()) {
            counterT[c - 'a']++;
        }

        if (Arrays.equals(counterS, counterT)) return true;
        return false;
    }
}

/**
1. use char[] as a counter, count the appearance of each character.
2. use 'a' for positioning.
*/