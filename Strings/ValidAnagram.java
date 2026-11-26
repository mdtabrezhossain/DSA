class ValidAnagram {
    boolean isAnagram(String text1, String text2) {
        if (text1.length() < text1.length() || text2.length() < text2.length())
            return false;

        int[] characters = new int[256];

        for (int c : text1.toCharArray())
            characters[c]++;

        for (int c : text2.toCharArray()) {
            characters[c]--;

            if (characters[c] < 0)
                return false;
        }

        return true;
    }
}
