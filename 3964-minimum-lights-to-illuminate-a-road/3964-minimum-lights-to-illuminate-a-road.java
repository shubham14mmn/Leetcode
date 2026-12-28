
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n + 1];

        // Step 1: Calculate existing bulb coverage
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Build visibility array
        boolean[] visible = new boolean[n];
        int coverage = 0;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];
            visible[i] = coverage > 0;
        }

        // Step 3: Greedily install additional bulbs
        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (!visible[i]) {
                int j = Math.min(i + 1, n - 1);

                ans++;

                // Mark positions illuminated by new bulb
                for (int k = Math.max(0, j - 1);
                     k <= Math.min(n - 1, j + 1); k++) {
                    visible[k] = true;
                }
            }
        }

        return ans;
    }
}
