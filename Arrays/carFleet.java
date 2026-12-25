import java.util.*;

class carFleet {
    public int carFleetQ(int target, int[] position, int[] speed) {
        int n = position.length;
        double[][] cars = new double[n][2];

        for (int i = 0; i < n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = (double) (target - position[i]) / speed[i];
        }

        // Sort descending by starting position (closest to target first)
        Arrays.sort(cars, (a, b) -> Double.compare(b[0], a[0]));

        int ans = 0;
        double leadScore = 0;

        for (int i = 0; i < n; i++) {
            double score = cars[i][1];
            if (score > leadScore) {
                ans++;
                leadScore = score;
            }
        }

        return ans;
    }
}