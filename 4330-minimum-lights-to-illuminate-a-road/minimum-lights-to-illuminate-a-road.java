class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Record existing bulb coverage.
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int answer = 0;
        int coverage = 0;
        int unlitLength = 0;

        for (int i = 0; i <= n; i++) {
            coverage += diff[i];

            if (i == n || coverage > 0) {
                answer += (unlitLength + 2) / 3;
                unlitLength = 0;
            } else {
                unlitLength++;
            }
        }

        return answer;
    }
}