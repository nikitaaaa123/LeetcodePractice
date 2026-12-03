
from collections import deque

class Solution:
    def sortItems(self, n, m, group, beforeItems):
        for i in range(n):
            if group[i] == -1:
                group[i] = m
                m += 1

        item_graph = [[] for _ in range(n)]
        group_graph = [[] for _ in range(m)]

        item_indegree = [0] * n
        group_indegree = [0] * m

        for i in range(n):
            for prev in beforeItems[i]:
                item_graph[prev].append(i)
                item_indegree[i] += 1

                if group[prev] != group[i]:
                    group_graph[group[prev]].append(group[i])
                    group_indegree[group[i]] += 1

        def topo(graph, indegree):
            q = deque(i for i in range(len(indegree))
                      if indegree[i] == 0)
            result = []

            while q:
                node = q.popleft()
                result.append(node)

                for nei in graph[node]:
                    indegree[nei] -= 1
                    if indegree[nei] == 0:
                        q.append(nei)

            return result if len(result) == len(indegree) else []

        group_order = topo(group_graph, group_indegree)
        item_order = topo(item_graph, item_indegree)

        if not group_order or not item_order:
            return []

        grouped = [[] for _ in range(m)]

        for item in item_order:
            grouped[group[item]].append(item)

        ans = []
        for g in group_order:
            ans.extend(grouped[g])

        return ans
