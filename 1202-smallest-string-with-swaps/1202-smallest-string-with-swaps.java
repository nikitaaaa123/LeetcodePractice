class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int[] p = new int[n];

        for (int i = 0; i < n; i++) p[i] = i;

        for (List<Integer> pair : pairs) {
            int a = pair.get(0), b = pair.get(1);
            int x = find(p, a), y = find(p, b);
            if (x != y) p[x] = y;
        }

        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(p, i);
            map.putIfAbsent(root, new PriorityQueue<>());
            map.get(root).offer(s.charAt(i));
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {
            ans.append(map.get(find(p, i)).poll());
        }

        return ans.toString();
    }

    private int find(int[] p, int x) {
        if (p[x] != x) p[x] = find(p, p[x]);
        return p[x];
    }
}