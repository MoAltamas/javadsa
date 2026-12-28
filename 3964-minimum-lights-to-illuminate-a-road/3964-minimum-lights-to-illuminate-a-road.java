
class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark coverage of existing bulbs
        for (int i = 0; i < n; i++) {

            int v = lights[i];

            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        int active = 0;
        int ans = 0;

        // Check every position
        for (int i = 0; i < n; i++) {

            active += diff[i];

            // If position is not illuminated
            if (active == 0) {

                ans++;

                // New bulb covers i, i+1 and i+2
                active++;

                diff[Math.min(i + 3, n)]--;
            }
        }

        return ans;
    }
}
