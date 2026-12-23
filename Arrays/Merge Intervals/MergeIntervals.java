class MergeIntervals {
    int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        ArrayList<int[]> result = new ArrayList<>();

        int currentStart = intervals[0][0];
        int currentEnd = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {
            int nextStart = intervals[i][0];
            int nextEnd = intervals[i][1];

            if (currentEnd < nextStart) {
                result.add(new int[] { currentStart, currentEnd });

                currentStart = nextStart;
                currentEnd = nextEnd;
            } else
                currentEnd = Math.max(currentEnd, nextEnd);
        }

        result.add(new int[] { currentStart, currentEnd });

        return result.toArray(new int[result.size()][]);
    }
}