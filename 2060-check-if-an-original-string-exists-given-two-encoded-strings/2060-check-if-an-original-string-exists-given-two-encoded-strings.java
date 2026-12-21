
import java.util.*;

class Solution {
    String s1, s2;
    Set<String> visited = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        return dfs(0, 0, 0);
    }

    boolean dfs(int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        visited.add(key);

        // Process digits in s1
        int num = 0;

        for (int k = i; k < Math.min(i + 3, s1.length()); k++) {
            char c = s1.charAt(k);

            if (!Character.isDigit(c)) break;

            num = num * 10 + (c - '0');

            if (dfs(k + 1, j, diff + num)) {
                return true;
            }
        }

        // Process digits in s2
        num = 0;

        for (int k = j; k < Math.min(j + 3, s2.length()); k++) {
            char c = s2.charAt(k);

            if (!Character.isDigit(c)) break;

            num = num * 10 + (c - '0');

            if (dfs(i, k + 1, diff - num)) {
                return true;
            }
        }

        // s1 has extra characters to match
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {
            if (dfs(i, j + 1, diff - 1)) {
                return true;
            }
        }

        // s2 has extra characters to match
        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {
            if (dfs(i + 1, j, diff + 1)) {
                return true;
            }
        }

        // Both current characters must match
        if (diff == 0 && i < s1.length()
                && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && s1.charAt(i) == s2.charAt(j)) {

            if (dfs(i + 1, j + 1, 0)) {
                return true;
            }
        }

        return false;
    }
}
