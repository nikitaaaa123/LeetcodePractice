class Solution {
public:
    int nthUglyNumber(int n, int a, int b, int c) {
        long long low = 1, high = 2e9;

        long long ab = lcm((long long)a, (long long)b);
        long long bc = lcm((long long)b, (long long)c);
        long long ac = lcm((long long)a, (long long)c);
        long long abc = lcm(ab, (long long)c);

        while (low < high) {
            long long mid = low + (high - low) / 2;

            long long count = mid / a + mid / b + mid / c
                            - mid / ab - mid / bc - mid / ac
                            + mid / abc;

            if (count >= n)
                high = mid;
            else
                low = mid + 1;
        }

        return low;
    }
};