class Solution(object):
    def findCenter(self, edges):

        j = edges[0][0]
        k = edges[0][1]

        for i in edges:
            if j in i:
                continue
            else:
                j = 0
            if k in i:
                continue
            else:
                k = 0

        return j if j !=0 else k




