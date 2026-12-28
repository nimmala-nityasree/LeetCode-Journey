class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] cover = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                cover[l]++;
                cover[r + 1]--;
            }
        }

        int active = 0;
        int ans = 0;
        int i = 0;

        while (i < n) {
            active += cover[i];

            if (active > 0) {
                i++;
            } else {
                ans++;

                int pos = Math.min(n - 1, i + 1);
                int l = Math.max(0, pos - 1);
                int r = Math.min(n - 1, pos + 1);

                cover[l]++;
                cover[r + 1]--;

                active++;

                i++;
            }
        }

        return ans;
    }
}
