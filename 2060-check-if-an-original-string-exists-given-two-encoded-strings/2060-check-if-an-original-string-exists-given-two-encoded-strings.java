
class Solution {
    Map<String, Boolean> dp = new HashMap<>();

    public boolean possiblyEquals(String s1, String s2) {
        return dfs(s1, s2, 0, 0, 0);
    }

    boolean dfs(String s1, String s2, int i, int j, int diff) {
        if (i == s1.length() && j == s2.length())
            return diff == 0;

        String key = i + "," + j + "," + diff;
        if (dp.containsKey(key)) return dp.get(key);

        boolean ans = false;

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < s1.length() && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + s1.charAt(k) - '0';
                if (dfs(s1, s2, k + 1, j, diff + num))
                    return dp.put(key, true) == null || true;
            }
        } else if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < s2.length() && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + s2.charAt(k) - '0';
                if (dfs(s1, s2, i, k + 1, diff - num))
                    return dp.put(key, true) == null || true;
            }
        } else if (diff > 0 && j < s2.length()) {
            ans = dfs(s1, s2, i, j + 1, diff - 1);
        } else if (diff < 0 && i < s1.length()) {
            ans = dfs(s1, s2, i + 1, j, diff + 1);
        } else if (i < s1.length() && j < s2.length() &&
                   s1.charAt(i) == s2.charAt(j)) {
            ans = dfs(s1, s2, i + 1, j + 1, 0);
        }

        dp.put(key, ans);
        return ans;
    }
}
