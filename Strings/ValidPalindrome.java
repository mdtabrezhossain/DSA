class ValidPalindrome {
    boolean isPalindrome(String text) {
        int i = 0;
        int j = text.length() - 1;

        while (i <= j) {
            char c1 = text.charAt(i);
            char c2 = text.charAt(j);

            if (!Character.isLetterOrDigit(c1)) {
                i++;
                continue;
            }

            if (!Character.isLetterOrDigit(c2)) {
                j--;
                continue;
            }

            if (Character.toLowerCase(c1) != Character.toLowerCase(c2))
                return false;

            i++;
            j--;
        }

        return true;
    }
}
