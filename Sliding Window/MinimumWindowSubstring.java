class MinimumWindowSubstring {
    String minWindow(String text, String target) {
        int minLength = Integer.MAX_VALUE;
        String result = "";

        for (int i = 0; i < text.length(); i++) {
            for (int j = i; j < text.length(); j++) {
                String substring = text.substring(i, j + 1);

                if (containsAll(substring, target)) {
                    if (substring.length() < minLength) {
                        minLength = substring.length();
                        result = substring;
                    }
                }
            }
        }

        return result;
    }

    boolean containsAll(String text, String target) {
        int[] frequencies = new int[128];

        for (char c : target.toCharArray())
            frequencies[c]++;

        for (char c : text.toCharArray()) {
            if (frequencies[c] > 0)
                frequencies[c]--;
        }

        for (char c : target.toCharArray()) {
            if (frequencies[c] > 0)
                return false;
        }

        return true;
    }

    String minWindow2(String text, String target) {
        int[] frequencies = new int[128];

        for (char c : target.toCharArray())
            frequencies[c]++;

        String result = "";
        int minLength = Integer.MAX_VALUE;

        int start = 0;
        int end = 0;
        int requiredChars = target.length();

        while (end < text.length()) {
            char c = text.charAt(end);

            if (frequencies[c] > 0)
                requiredChars--;

            frequencies[c]--;

            while (requiredChars == 0) {
                int length = end - start + 1;

                if (length < minLength) {
                    result = text.substring(start, end + 1);
                    minLength = length;
                }

                c = text.charAt(start);
                frequencies[c]++;

                if (frequencies[c] > 0)
                    requiredChars++;

                start++;
            }

            end++;
        }

        return result;
    }
}
