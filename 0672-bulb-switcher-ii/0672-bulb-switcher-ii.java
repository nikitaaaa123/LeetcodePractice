
import java.util.*;

class Solution {
    public int flipLights(int n, int presses) {
        Set<Integer> states = new HashSet<>();
        states.add(0);

        for (int p = 0; p < presses; p++) {
            Set<Integer> next = new HashSet<>();

            for (int state : states) {
                for (int i = 0; i < 4; i++) {
                    next.add(state ^ (1 << i));
                }
            }

            states = next;
        }

        Set<String> result = new HashSet<>();

        for (int state : states) {
            boolean[] bulbs = new boolean[n];

            for (int i = 0; i < n; i++) {
                boolean on = true;

                if ((state & 1) != 0) on = !on;
                if ((state & 2) != 0 && (i + 1) % 2 == 0) on = !on;
                if ((state & 4) != 0 && (i + 1) % 2 == 1) on = !on;
                if ((state & 8) != 0 && (i + 1) % 3 == 1) on = !on;

                bulbs[i] = on;
            }

            result.add(Arrays.toString(bulbs));
        }

        return result.size();
    }
}
