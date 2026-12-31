class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int j = 0;
        for (String w : words) {
            for (int k = 0; k < w.length(); k++) {
                if (j == s.length() || s.charAt(j) != w.charAt(k)) {
                    return false;
                }
                j++;
            }
            if (j == s.length()) {
                return true;
            }
        }
        return false;
    }
}