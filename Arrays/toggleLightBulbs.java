import java.util.*;

class toggleLightBulbs {
    public List<Integer> toggleLightBulbsQ(List<Integer> bulbs) {
        boolean[] isOn = new boolean[101];
        for (int b : bulbs) {
            isOn[b] = !isOn[b];
        }

        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}