
class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 6);

        Set<Integer> states = new HashSet<>();

        for (int mask = 0; mask < 16; mask++) {
            int count = Integer.bitCount(mask);

            if (count > presses || (presses - count) % 2 != 0) {
                continue;
            }

            int state = (1 << n) - 1;

            if ((mask & 1) != 0) {
                state ^= (1 << n) - 1;
            }

            if ((mask & 2) != 0) {
                for (int i = 1; i < n; i += 2) {
                    state ^= (1 << i);
                }
            }

            if ((mask & 4) != 0) {
                for (int i = 0; i < n; i += 2) {
                    state ^= (1 << i);
                }
            }

            if ((mask & 8) != 0) {
                for (int i = 0; i < n; i += 3) {
                    state ^= (1 << i);
                }
            }

            states.add(state);
        }

        return states.size();
    }
}
