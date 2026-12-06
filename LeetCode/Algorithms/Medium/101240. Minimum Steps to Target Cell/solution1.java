class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
        
        int m = grid.length;
        int n = grid[0].length;

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        int[] bits = {1, 2, 4, 8};

        int[][] dist = new int[m][n];

        for(int[] row : dist) {
            Arrays.fill(row, -1);
        }

        Queue<int[]> queue = new LinkedList<>();

        for(int r = 0; r < m; r++) {
            
            for(int c = 0; c < n; c++) {

                int mask = grid[r][c];

                boolean entrance = false;

                for(int d = 0; d < 4; d++) {

                    if((mask & bits[d]) != 0) {

                        int nr = r + dr[d];
                        int nc = c + dc[d];

                        if(nr < 0 || nr >= m ||
                           nc < 0 || nc >= n) {

                            entrance = true;
                            break;
                        }
                    }
                }

                if(entrance) {
                    dist[r][c] = 1;
                    queue.offer(new int[]{r, c});
                }
            }
        }

        while(!queue.isEmpty()) {

            int[] current = queue.poll();

            int r = current[0];
            int c = current[1];

            if(r == target[0] && c == target[1]) {
                return dist[r][c];
            }

            int mask = grid[r][c];

            for(int d = 0; d < 4; d++) {
                
                if((mask & bits[d]) == 0) {
                    continue;
                }

                int nr = r + dr[d];
                int nc = c + dc[d];

                if(nr < 0 || nr >= m ||
                   nc < 0 || nc >= n) {
                    continue;
                }

                if(dist[nr][nc] != -1) {
                    continue;
                }

                dist[nr][nc] = dist[r][c] + 1;
                queue.offer(new int[]{nr, nc});
            }
        }

        return -1;
    }
}