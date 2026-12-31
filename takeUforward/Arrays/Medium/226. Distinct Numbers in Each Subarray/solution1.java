class Solution {

    public List<Integer> distinctNumbers(int[] nums, int k) {

        int n = nums.length;

        List<Integer> ans = new ArrayList<>();

        HashMap<Integer, Integer> map = new HashMap<>();

        // Build the first window
        for (int i = 0; i < k; i++) {

            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        ans.add(map.size());

        // Slide the window
        for (int i = k; i < n; i++) {

            // Remove outgoing element
            int outgoing = nums[i - k];

            map.put(outgoing, map.get(outgoing) - 1);

            if (map.get(outgoing) == 0) {
                map.remove(outgoing);
            }

            // Add incoming element
            int incoming = nums[i];

            map.put(incoming, map.getOrDefault(incoming, 0) + 1);

            // Store distinct count
            ans.add(map.size());
        }

        return ans;
    }
}