class Solution {
    public int scoresSum(int[] nums) {
        
        int totalScore = 0;

        for (int num : nums) {

            int[] freq = new int[10];

            while (num > 0) {
                int digit = num % 10;
                freq[digit]++;
                num /= 10;
            }

            for (int digit = 0; digit <= 9; digit++) {

                if (freq[digit] >= 2) {
                    totalScore += digit * freq[digit];
                }
            }
        }

        return totalScore;
    }
}