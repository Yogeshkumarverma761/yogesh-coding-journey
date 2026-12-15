
import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> ans = new ArrayList<>();

        // Four directions: up, down, left, right
        int[][] dir = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // Start BFS whenever unvisited farmland is found
                if (land[i][j] == 1) {

                    Queue<int[]> q = new LinkedList<>();
                    q.offer(new int[]{i, j});

                    // Mark as visited
                    land[i][j] = 0;

                    // Initialize minimum and maximum coordinates
                    int minRow = i, minCol = j;
                    int maxRow = i, maxCol = j;

                    while (!q.isEmpty()) {

                        int[] curr = q.poll();

                        int r = curr[0];
                        int c = curr[1];

                        // Update boundaries
                        minRow = Math.min(minRow, r);
                        minCol = Math.min(minCol, c);

                        maxRow = Math.max(maxRow, r);
                        maxCol = Math.max(maxCol, c);

                        // Explore all four directions
                        for (int[] d : dir) {

                            int nr = r + d[0];
                            int nc = c + d[1];

                            // Check boundaries and farmland
                            if (nr >= 0 && nr < m &&
                                nc >= 0 && nc < n &&
                                land[nr][nc] == 1) {

                                q.offer(new int[]{nr, nc});

                                // Mark visited
                                land[nr][nc] = 0;
                            }
                        }
                    }

                    // Store rectangle coordinates
                    ans.add(new int[]{
                        minRow, minCol, maxRow, maxCol
                    });
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
