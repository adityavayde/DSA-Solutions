class Solution {
    public long findPermutationDifference(String s, String t) {
        int n = s.length();

        int[] freq = new int[26];

        for (int i = 0; i < n; i++) {
            freq[s.charAt(i) - 'a']++;
        }

        String[] temp = {s, t};
        
        int[][] positions = new int[26][];

        for (int i = 0; i < 26; i++) {
            positions[i] = new int[freq[i]];
        }

        int[] index = new int[26];

        for (int i = 0; i < n; i++) {
            int ch = temp[0].charAt(i) - 'a';

            positions[ch][index[ch]++] = i;
        }

        int[] pointer = new int[26];

        long result = 0;

        for (int j = 0; j < n; j++) {

            int ch = temp[1].charAt(j) - 'a';

            int originalPosition = positions[ch][pointer[ch]++];

            result += Math.abs(originalPosition - j);
        }

        return result;
    }
}