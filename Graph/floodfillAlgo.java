public class floodfillAlgo {

    // Recursive helper function
    public void helper(int[][] image, int sr, int sc, int color, boolean[][] vis, int orgCol) {
        // Base cases: Check boundaries and conditions
        if (sr < 0 || sc < 0 || sr >= image.length || sc >= image[0].length
                || vis[sr][sc] || image[sr][sc] != orgCol) {
            return;
        }

        // Mark as visited
        vis[sr][sc] = true;

        // Change the color
        image[sr][sc] = color;

        // Recursive calls in 4 directions
        helper(image, sr, sc - 1, color, vis, orgCol); // Left
        helper(image, sr, sc + 1, color, vis, orgCol); // Right
        helper(image, sr - 1, sc, color, vis, orgCol); // Up
        helper(image, sr + 1, sc, color, vis, orgCol); // Down
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int orgCol = image[sr][sc]; // Store original color

        // If the color is already the target color, return early
        if (orgCol == color) {
            return image;
        }

        boolean[][] vis = new boolean[image.length][image[0].length]; // Visited array
        helper(image, sr, sc, color, vis, orgCol);
        return image;
    }

    // Test the flood fill algorithm
    public static void main(String[] args) {
        floodfillAlgo obj = new floodfillAlgo();
        int[][] image = {
                {1, 1, 1},
                {1, 1, 0},
                {1, 0, 1}
        };
        int sr = 1, sc = 1, newColor = 2;

        int[][] result = obj.floodFill(image, sr, sc, newColor);

        // Print the updated image
        for (int[] row : result) {
            for (int pixel : row) {
                System.out.print(pixel + " ");
            }
            System.out.println();
        }
    }
}
