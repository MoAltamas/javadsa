
import java.util.*;

class Solution {
    public int largestInteger(int num) {

        String s = String.valueOf(num);

        List<Integer> odd = new ArrayList<>();
        List<Integer> even = new ArrayList<>();

        // Separate odd and even digits
        for (char ch : s.toCharArray()) {
            int digit = ch - '0';

            if (digit % 2 == 0) {
                even.add(digit);
            } else {
                odd.add(digit);
            }
        }

        // Sort both groups in descending order
        Collections.sort(odd, Collections.reverseOrder());
        Collections.sort(even, Collections.reverseOrder());

        int oddIndex = 0;
        int evenIndex = 0;

        StringBuilder result = new StringBuilder();

        // Reconstruct the largest number
        for (char ch : s.toCharArray()) {
            int digit = ch - '0';

            if (digit % 2 == 0) {
                result.append(even.get(evenIndex++));
            } else {
                result.append(odd.get(oddIndex++));
            }
        }

        return Integer.parseInt(result.toString());
    }
}
