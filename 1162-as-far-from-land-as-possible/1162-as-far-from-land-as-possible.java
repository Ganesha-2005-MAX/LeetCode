class Solution {
    public int maxDistance(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] dist = new int[n][m];
        Queue<int[]> q = new LinkedList<>();
        for(int i = 0; i < n; i++) {
            Arrays.fill(dist[i], -1);
            for(int j = 0; j < m; j++) {
                if(grid[i][j] == 1) {
                    q.add(new int[]{i, j});
                    dist[i][j] = 0;
                }
            }
        }
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};
        int g = -1;
        while(!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            for(int k = 0; k < 4; k++) {
                int nr = r + dx[k];
                int nc = c + dy[k];
                if(nr >= 0 && nc >= 0 && nr < n && nc < m && dist[nr][nc] == -1) {
                    dist[nr][nc] = dist[r][c] + 1;
                    g = Math.max(g, dist[nr][nc]);
                    q.add(new int[]{nr, nc});
                }
            }
        }
        return g;
    }
}
