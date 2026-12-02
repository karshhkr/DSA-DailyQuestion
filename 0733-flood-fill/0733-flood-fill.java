
class Solution {

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        int originalColor = image[sr][sc];

        // Already same color: nothing to change
        if (originalColor == color) {
            return image;
        }

        dfs(image, sr, sc, originalColor, color);

        return image;
    }

    private void dfs(int[][] image, int row, int col,
                     int originalColor, int newColor) {

        // Boundary check
        if (row < 0 || col < 0 ||
            row >= image.length ||
            col >= image[0].length) {
            return;
        }

        // Stop if cell has a different color
        if (image[row][col] != originalColor) {
            return;
        }

        // Change current cell
        image[row][col] = newColor;

        // Visit 4 directions
        dfs(image, row - 1, col, originalColor, newColor); // Up
        dfs(image, row + 1, col, originalColor, newColor); // Down
        dfs(image, row, col - 1, originalColor, newColor); // Left
        dfs(image, row, col + 1, originalColor, newColor); // Right
    }
}
