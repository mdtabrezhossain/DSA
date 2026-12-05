import java.util.HashMap;

class Solution {
    int longestPalindrome(String text) {
        HashMap<Character, Integer> map = new HashMap<>();
        int oddCount = 0;

        for (char c : text.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);

            int freq = map.get(c);

            if (freq % 2 != 0)
                oddCount++;
            else
                oddCount--;
        }

        return oddCount > 0 ? text.length() - oddCount + 1 : text.length();
    }
}