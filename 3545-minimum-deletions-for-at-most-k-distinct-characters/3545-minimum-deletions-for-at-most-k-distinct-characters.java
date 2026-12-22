
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Count frequency of each character
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        // Store frequencies
        List<Integer> freq = new ArrayList<>(map.values());

        // Sort frequencies in ascending order
        Collections.sort(freq);

        int ans = 0;
        int n = freq.size();

        // Delete characters with minimum frequencies
        for (int i = 0; i < n - k; i++) {
            ans += freq.get(i);
        }

        return ans;
    }
}
