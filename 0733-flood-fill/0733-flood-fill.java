class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int originalColor = image[sr][sc];

        if (originalColor == color) {
            return image;
        }

        dfs(image, sr, sc, color, originalColor);

        return image;
    }

    public void dfs(int[][] grid, int sr, int sc, int color, int originalColor) {

        if (sr < 0 || sc < 0 || sr >= grid.length || sc >= grid[0].length || grid[sr][sc] != originalColor) return;

        grid[sr][sc] = color;

        dfs(grid, sr - 1, sc, color, originalColor);
        dfs(grid, sr + 1, sc, color, originalColor);
        dfs(grid, sr, sc - 1, color, originalColor);
        dfs(grid, sr, sc + 1, color, originalColor);
    }
}