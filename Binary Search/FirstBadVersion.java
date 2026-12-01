class FirstBadVersion extends VersionControl {
    public int firstBadVersion(int totalVersions) {
        int result = 0;
        int start = 1;
        int end = totalVersions;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (isBadVersion(mid)) {
                result = mid;
                end = mid - 1;
            } else
                start = mid + 1;
        }

        return result;
    }
}

/*
 * The isBadVersion API is defined in the parent class VersionControl.
 * boolean isBadVersion(int version);
 */