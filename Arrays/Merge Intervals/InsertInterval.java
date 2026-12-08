import java.util.ArrayList;
import java.util.List;

class InsertInterval {
    int[][] insert(int[][] intervals, int[] newInterval) {
        int i = 0;
        List<int[]> result = new ArrayList<>();

        int newStart = newInterval[0];

        while (i < intervals.length) {
            int currentEnd = intervals[i][1];

            if (currentEnd >= newStart)
                break;

            result.add(intervals[i]);

            i++;
        }

        int newEnd = newInterval[1];

        while (i < intervals.length) {
            int currentStart = intervals[i][0];

            if (currentStart > newEnd)
                break;

            int currentEnd = intervals[i][1];
            newStart = Math.min(newStart, currentStart);
            newEnd = Math.max(newEnd, currentEnd);

            i++;
        }

        result.add(new int[] { newStart, newEnd });

        while (i < intervals.length) {
            result.add(intervals[i]);
            i++;
        }

        return result.toArray(new int[result.size()][]);
    }
}
