class Solution {
    public List<Integer> majorityElementTwo(int[] nums) {
        int n = nums.length;

        List<Integer> result = new ArrayList<>();

        Map<Integer, Integer> map = new HashMap<>();

        int minimum = (n / 3) + 1;

        for (int i = 0; i < n; i++) {
            
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);

            if(map.get(nums[i]) == minimum) {
                result.add(nums[i]);
            }

            if(result.size() == 2) {
                break;
            }
        }

        return result;
    }
}