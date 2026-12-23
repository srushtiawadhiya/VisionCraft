
class Solution {
    public long appealSum(String s) {
        long total = 0;
        long contribution = 0;

        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            int index = ch - 'a';

            contribution += i - lastSeen[index];

            total += contribution;

            lastSeen[index] = i;
        }

        return total;
    }
}
