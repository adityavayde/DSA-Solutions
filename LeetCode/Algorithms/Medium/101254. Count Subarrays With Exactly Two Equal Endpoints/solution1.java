class Solution {
    public int countSubarrays(int[] nums) {

        Map<Integer, Integer> lastIndex = new HashMap<>();

        int count = 0;

        for(int i = 0; i < nums.length; i++) {

            int num = nums[i];

            if(lastIndex.containsKey(num)) {
                count++;
            }

            lastIndex.put(num, i);
        }

        return count;
    }
}