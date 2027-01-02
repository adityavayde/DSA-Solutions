class Solution {
    public int longestValidSubarray(int[] nums) {
        
        int n = nums.length;
        int maxLength = 0;

        for (int i = 0; i < n; i++) {

            long sum = 0;
            Set<Long> set = new HashSet<>();

            for (int j = i; j < n; j++) {

                sum += nums[j];
                set.add((long) nums[j]);

                int length = j - i + 1;

                if (sum % length == 0) {

                    long average = sum / length;

                    if (!set.contains(average)) {
                        maxLength = Math.max(maxLength, length);
                    }
                }
            }
        }

        return maxLength;
    }
}