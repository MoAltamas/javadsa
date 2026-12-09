
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] map = new boolean[128][128];

        // Store allowed replacements
        for (char[] m : mappings) {
            map[m[0]][m[1]] = true;
        }

        int n = s.length();
        int len = sub.length();

        // Check every possible substring
        for (int i = 0; i <= n - len; i++) {

            boolean match = true;

            for (int j = 0; j < len; j++) {

                char subChar = sub.charAt(j);
                char sChar = s.charAt(i + j);

                // Same character or allowed replacement
                if (subChar != sChar && !map[subChar][sChar]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}
