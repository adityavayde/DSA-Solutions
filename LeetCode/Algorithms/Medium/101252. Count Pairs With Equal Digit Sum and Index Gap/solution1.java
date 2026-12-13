class Solution {
    public long countPairs(int[] nums, int d) {

        HashMap<Integer, Integer> map = new HashMap<>();

        long ans = 0;

        for(int j = d; j < nums.length; j++) {

            int i = j - d;

            int sum = digitSum(nums[i]);

            map.put(sum, map.getOrDefault(sum, 0) + 1);

            int currentSum = digitSum(nums[j]);

            ans += map.getOrDefault(currentSum, 0);
        }

        return ans;
    }

    private int digitSum(int num) {

        int sum = 0;

        while(num > 0) {

            sum += num % 10;

            num /= 10;
        }

        return sum;
    }
}