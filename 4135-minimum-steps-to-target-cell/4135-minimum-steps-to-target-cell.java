class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
        int m = grid.length;
        int n = grid[0].length;
        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};
        int[] mask = {1, 2, 4, 8};
        boolean[][] visited = new boolean[m][n];
        Queue<int[]> queue = new ArrayDeque<>();
        int tr=target[0];
        int tc=target[1];
        visited[tr][tc] = true;
        queue.offer(new int[]{tr, tc, 0});
        while(!queue.isEmpty()){
            int[] curr = queue.poll();
            int r=curr[0];
            int c=curr[1];
            int dist=curr[2];
            for(int d=0;d<4;d++){
                if((grid[r][c] & mask[d]) != 0){
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    if(nr < 0 || nr >= m || nc < 0 || nc >= n){
                        return dist + 1;
                    }
                    if(!visited[nr][nc]){
                        visited[nr][nc]=true;
                        queue.offer(new int[]{nr, nc, dist + 1});
                    }
                }
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna