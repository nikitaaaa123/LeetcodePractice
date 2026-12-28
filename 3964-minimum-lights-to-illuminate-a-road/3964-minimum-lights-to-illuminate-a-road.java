
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark the coverage of existing bulbs
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int count = 0;
        int coveredUntil = 0;
        int ans = 0;

        // Greedily place additional bulbs
        for (int i = 0; i < n; i++) {
            count += diff[i];

            if (count == 0 && i >= coveredUntil) {
                ans++;
                coveredUntil = i + 3;
            }
        }

        return ans;
    }
}
