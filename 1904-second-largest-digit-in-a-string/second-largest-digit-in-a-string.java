class Solution {
    public int secondHighest(String s) {
        boolean[] seen = new boolean[10];
        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) seen[ch - '0'] = true;
        }
        int count = 0;
        for (int d = 9; d >= 0; d--) {
            if (seen[d] && ++count == 2) return d;
        }
        return -1;
    }
}