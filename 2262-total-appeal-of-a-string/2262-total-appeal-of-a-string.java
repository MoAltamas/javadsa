
import java.util.Arrays;

class Solution {
    public long appealSum(String s) {

        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long ans = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {

            int ch = s.charAt(i) - 'a';

            ans += (long)(i - lastSeen[ch]) * (n - i);

            lastSeen[ch] = i;
        }

        return ans;
    }
}
