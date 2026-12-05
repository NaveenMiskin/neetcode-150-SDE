class Solution {
    class Pair {
        int row, col, time;
        Pair(int row, int col, int time) {
            this.row = row;
            this.col = col;
            this.time = time;
        }
    }
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        Queue<Pair> q = new LinkedList<>();
        boolean[][] vis = new boolean[m][n];

        int freshOrange = 0;
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(grid[i][j] == 2) {
                    vis[i][j] = true;
                    q.offer(new Pair(i, j, 0));
                }
                if(grid[i][j] == 1) {
                    freshOrange++;
                }
            }
        }

        int totalTime = 0;
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        int processedOrange = 0;
        while(!q.isEmpty()) {
            Pair cur = q.poll();

            int row = cur.row;
            int col = cur.col;
            int time = cur.time;

            totalTime = Math.max(totalTime, time);

            for(int i = 0; i < 4; i++) {
                int adjRow = row + dr[i];
                int adjCol = col + dc[i];

                if(adjRow >= 0 && adjRow < m && adjCol >= 0 && adjCol < n &&
                        !vis[adjRow][adjCol] && grid[adjRow][adjCol] == 1) {
                            vis[adjRow][adjCol] = true;
                            processedOrange++;
                            q.offer(new Pair(adjRow, adjCol, time + 1));
                }
            }
        }
        if(processedOrange != freshOrange) {
            return -1;
        }
        return totalTime;
    }
}
