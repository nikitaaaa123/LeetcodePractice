
class Solution:
    def maxProfit(self, n: int, edges: List[List[int]], score: List[int]) -> int:

        pre = [0] * n

        for u, v in edges:
            pre[v] |= (1 << u)

        total = 1 << n

        dp = [-1] * total
        dp[0] = 0

        for mask in range(total):

            if dp[mask] == -1:
                continue

            pos = mask.bit_count() + 1

            for i in range(n):

                bit = 1 << i

                if mask & bit:
                    continue

                if (mask & pre[i]) == pre[i]:

                    new_mask = mask | bit

                    profit = dp[mask] + score[i] * pos

                    dp[new_mask] = max(dp[new_mask], profit)

        return dp[-1]
