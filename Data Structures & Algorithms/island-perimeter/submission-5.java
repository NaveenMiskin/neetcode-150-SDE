class Solution {
    class Pair {
        int row, col;
        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }
    public int islandPerimeter(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int sr = -1;
        int sc = -1;
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 1) {
                    sr = i;
                    sc = j;
                    break;
                }
            }
            if(sr != -1) break;
        }

        if(sr == -1) return 0;

        boolean[][] vis = new boolean[m][n];
        vis[sr][sc] = true;

        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(sr, sc));

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        int totalSquare = 0;
        int sharedEdge = 0;

        while(!q.isEmpty()) {
            Pair cur = q.poll();

            int row = cur.row;
            int col = cur.col;

            totalSquare++;

            for(int i = 0; i < 4; i++) {
                int r = row + dr[i];
                int c = col + dc[i];

                if(r >= 0 && r < m && c >= 0 && c < n && grid[r][c] == 1) {
                    sharedEdge++;

                    if(!vis[r][c]) {
                        vis[r][c] = true;
                        q.offer(new Pair(r, c));
                    }
                }
            }
        }
        return 4 * totalSquare - sharedEdge;
    }
}