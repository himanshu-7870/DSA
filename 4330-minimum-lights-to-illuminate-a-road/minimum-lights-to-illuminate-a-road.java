class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int ans = 0;
        int cur = 0;
        int i = 0;

        while (i < n) {
            cur += diff[i];
            if (cur > 0) {
                i++;
            } else {
                ans++;
                int end = Math.min(n - 1, i + 2);
                while (i < end) {
                    i++;
                    cur += diff[i];
                }
                i++;
            }
        }

        return ans;
    }
}