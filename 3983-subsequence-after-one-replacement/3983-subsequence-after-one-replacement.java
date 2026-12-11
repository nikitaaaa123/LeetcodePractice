
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int i0 = 0;
        int i1 = 0;

        for (int j = 0; j < m; j++) {

            if (i1 < n && s.charAt(i1) == t.charAt(j)) {
                i1++;
            }

            i1 = Math.max(i1, i0 + 1);

            if (i0 < n && s.charAt(i0) == t.charAt(j)) {
                i0++;
            }
        }

        return i1 >= n;
    }
}
