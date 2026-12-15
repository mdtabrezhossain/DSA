class NumberOfIslands {
    int m;
    int n;
    char[][] grid;

    boolean[][] visited;

    int[][] directions = {
            { 0, -1 },
            { 0, 1 },
            { -1, 0 },
            { 1, 0 }
    };

    int numIslands(char[][] grid) {
        this.grid = grid;
        m = grid.length;
        n = grid[0].length;

        visited = new boolean[m][n];

        int result = 0;

        for (int row = 0; row < grid.length; row++)
            for (int col = 0; col < grid[0].length; col++)
                if (grid[row][col] == '1' && !visited[row][col]) {
                    exploreIsland(row, col);
                    result++;
                }

        return result;
    }

    void exploreIsland(int row, int col) {
        if (grid[row][col] == '0')
            return;

        visited[row][col] = true;

        for (int[] direction : directions) {
            int i = row + direction[0];
            int j = col + direction[1];

            if (isValidLocation(i, j) && !visited[i][j])
                exploreIsland(i, j);
        }
    }

    boolean isValidLocation(int row, int col) {
        return row >= 0 && col >= 0 && row < m && col < n;
    }
}

class NumberOfIslands2 {
    int[][] directions = {
            { 0, -1 },
            { 0, 1 },
            { -1, 0 },
            { 1, 0 }
    };

    char[][] grid;
    int m;
    int n;

    public int numIslands(char[][] grid) {
        this.grid = grid;
        m = grid.length;
        n = grid[0].length;

        int result = 0;

        for (int row = 0; row < m; row++) {
            for (int col = 0; col < n; col++) {
                if (grid[row][col] == '1') {
                    exploreIsland(row, col);
                    result++;
                }
            }
        }

        return result;
    }

    void exploreIsland(int row, int col) {
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[] { row, col });
        grid[row][col] = '2';

        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            row = cell[0];
            col = cell[1];

            for (int[] direction : directions) {
                int nextRow = row + direction[0];
                int nextCol = col + direction[1];

                if (isValidLocation(nextRow, nextCol) && grid[nextRow][nextCol] == '1') {
                    queue.offer(new int[] { nextRow, nextCol });
                    grid[nextRow][nextCol] = '2';
                }
            }
        }
    }

    boolean isValidLocation(int row, int col) {
        return row >= 0 && col >= 0 && row < m && col < n;
    }
}