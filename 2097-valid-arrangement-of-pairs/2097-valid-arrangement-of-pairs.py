
from collections import defaultdict

class Solution(object):
    def validArrangement(self, pairs):

        graph = defaultdict(list)
        indegree = defaultdict(int)
        outdegree = defaultdict(int)

        # Build graph and calculate degrees
        for u, v in pairs:
            graph[u].append(v)
            outdegree[u] += 1
            indegree[v] += 1

        # Find starting node
        start = pairs[0][0]

        for node in outdegree:
            if outdegree[node] - indegree[node] == 1:
                start = node
                break

        # DFS using Hierholzer's Algorithm
        path = []

        def dfs(node):
            while graph[node]:
                next_node = graph[node].pop()
                dfs(next_node)

            path.append(node)

        dfs(start)

        # Reverse the path
        path.reverse()

        # Construct final pairs
        ans = []

        for i in range(len(path) - 1):
            ans.append([path[i], path[i + 1]])

        return ans
