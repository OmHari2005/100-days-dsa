import java.util.HashMap;

class Solution {
    String s1, s2;
    int n, m;
    HashMap<Long, Boolean> memo = new HashMap<>();

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        n = s1.length();
        m = s2.length();
        return dfs(0, 0, 0);
    }

    boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }

        long key = ((long) i * 50 + j) * 100000L + (diff + 50000);
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        boolean ans = false;

        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num)) {
                    ans = true;
                    break;
                }
            }
        } else if (j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - num)) {
                    ans = true;
                    break;
                }
            }
        } else if (diff == 0) {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(i + 1, j + 1, 0);
            }
        } else if (diff > 0) {
            if (j < m) {
                ans = dfs(i, j + 1, diff - 1);
            }
        } else {
            if (i < n) {
                ans = dfs(i + 1, j, diff + 1);
            }
        }

        memo.put(key, ans);
        return ans;
    }
}