class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int fresh = 0;
        Queue<int[]> q = new LinkedList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    q.offer(new int[] {i, j});
                }
                if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }
        if (fresh == 0) return 0;
        if (q.isEmpty()) return -1;
        int t = -1;
        while(!q.isEmpty()){
            int curr = q.size();
            while (curr-- > 0) {
                int[] cell = q.poll();
                int x = cell[0];
                int y = cell[1];
                if(y - 1 >= 0 && grid[x][y - 1] == 1) {
                    grid[x][y - 1] = 2; 
                    q.offer(new int[] {x, y - 1}); 
                    fresh--;
                }
                if(y + 1 < n && grid[x][y + 1] == 1){
                    grid[x][y + 1] = 2; 
                    q.offer(new int[] {x, y + 1}); 
                    fresh--;
                }
                if(x - 1 >= 0 && grid[x - 1][y] == 1){
                    grid[x - 1][y] = 2; 
                    q.offer(new int[] {x - 1, y}); 
                    fresh--;
                }
                if(x + 1 < m && grid[x + 1][y] == 1){
                    grid[x + 1][y] = 2; 
                    q.offer(new int[] {x + 1, y}); 
                    fresh--;
                }

            }
            t++;
        }
        if(fresh == 0) return t;
        return -1;
    }
}