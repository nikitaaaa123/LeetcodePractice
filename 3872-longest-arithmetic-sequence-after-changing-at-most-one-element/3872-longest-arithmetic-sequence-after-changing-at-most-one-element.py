class Solution:
    def longestArithmetic(self, nums: List[int]) -> int:
        n = len(nums)
        d = [0] * n

        for i in range(1, n):
            d[i] = nums[i] - nums[i - 1]

        l = [2] * n
        r = [2] * n
        l[0], r[-1] = 1, 1

        for i in range(2, n):
            if d[i] == d[i - 1]:
                l[i] = l[i - 1] + 1

        for i in range(n - 3, -1, -1):
            if d[i + 1] == d[i + 2]:
                r[i] = r[i + 1] + 1

        ans = 3

        for i in range(n):
            ans = max(ans, l[i], r[i])

            if i > 0:
                ans = max(ans, l[i - 1] + 1)

            if i < n - 1:
                ans = max(ans, r[i + 1] + 1)

            if 0 < i < n - 1:
                diff = nums[i + 1] - nums[i - 1]

                if diff % 2 == 0:
                    diff //= 2
                    k = 3

                    if i > 1 and diff == d[i - 1]:
                        k += l[i - 1] - 1

                    if i < n - 2 and diff == d[i + 2]:
                        k += r[i + 1] - 1

                    ans = max(ans, k)

        return ans