class SearchInRotatedSortedArray {
    int search(int[] numbers, int target) {
        int i = findPivot(numbers);

        int result = binarySearch(numbers, target, 0, i - 1);

        if (result != -1)
            return result;

        return binarySearch(numbers, target, i, numbers.length - 1);
    }

    private int findPivot(int[] numbers) {
        int start = 0;
        int end = numbers.length - 1;

        while (start < end) {
            int mid = start + (end - start) / 2;

            if (numbers[mid] > numbers[end])
                start = mid + 1;
            else
                end = mid;
        }

        return start;
    }

    private int binarySearch(int[] numbers, int target, int start, int end) {
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (numbers[mid] == target)
                return mid;
            else if (numbers[mid] < target)
                start = mid + 1;
            else
                end = mid - 1;
        }

        return -1;
    }

    int search2(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] == target)
                return mid;

            if (nums[mid] > nums[end]) {
                if (target >= nums[start] && target < nums[mid])
                    end = mid - 1;
                else
                    start = mid + 1;
            } else {
                if (target > nums[mid] && target <= nums[end])
                    start = mid + 1;
                else
                    end = mid - 1;
            }
        }

        return -1;
    }
}
