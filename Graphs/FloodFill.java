class FloodFill {
    int[][] floodFill(int[][] image, int startRow, int startCol, int color) {
        int m = image.length;
        int n = image[0].length;

        int startColor = image[startRow][startCol];

        if (startColor == color)
            return image;

        image[startRow][startCol] = color;

        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[] { startRow, startCol });

        int[][] directions = {
                { 0, -1 },
                { 0, 1 },
                { -1, 0 },
                { 1, 0 }
        };

        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int row = cell[0];
            int col = cell[1];

            for (int[] direction : directions) {
                int newRow = row + direction[0];
                int newCol = col + direction[1];

                if (isValid(newRow, newCol, m, n) && image[newRow][newCol] == startColor) {
                    image[newRow][newCol] = color;
                    queue.offer(new int[] { newRow, newCol });
                }
            }
        }

        return image;
    }

    boolean isValid(int row, int col, int m, int n) {
        return row >= 0 && col >= 0 && row < m && col < n;
    }
}