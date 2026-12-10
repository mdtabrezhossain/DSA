class LongestSubstringWithoutRepeatingCharacters {
    int lengthOfLongestSubstring(String text) {
        int result = 0;

        for (int i = 0; i < text.length(); i++) {
            Set<Character> set = new HashSet<>();

            for (int j = i; j < text.length(); j++) {
                char c = text.charAt(j);

                if (!set.contains(c))
                    set.add(c);
                else
                    break;
            }

            result = Math.max(result, set.size());
        }

        return result;
    }

    int lengthOfLongestSubstring2(String text) {
        int result = 0;

        int start = 0;
        int end = 0;

        Set<Character> set = new HashSet<>();

        while (end < text.length()) {
            char c = text.charAt(end);

            while (set.contains(c)) {
                set.remove(text.charAt(start));
                start++;
            }

            set.add(c);
            result = Math.max(result, end - start + 1);
        }

        return result;
    }

    int lengthOfLongestSubstring3(String text) {
        int result = 0;

        int start = 0;
        int end = 0;

        // Map to store each character and its last seen index
        HashMap<Integer, Integer> map = new HashMap<>();

        while (end < text.length()) {
            int c = text.charAt(end);

            // If the character has been seen before,
            // jump 'start' past its previous position
            if (map.containsKey(c))
                start = Math.max(start, map.get(c) + 1);

            // Update the character's latest index in the map
            map.put(c, end);

            // Calculate the maximum length of the current valid substring
            result = Math.max(result, end - start + 1);
        }

        return result;
    }
}