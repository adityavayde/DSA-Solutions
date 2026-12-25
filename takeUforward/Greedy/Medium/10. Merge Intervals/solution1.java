class Solution {
    public List<List<Integer>> merge(List<List<Integer>> intervals) {
        // Sort intervals based on start value
        intervals.sort((a, b) -> a.get(0) - b.get(0));

        // List to store merged intervals
        List<List<Integer>> merged = new ArrayList<>();

        // Traverse all intervals
        for (List<Integer> interval : intervals) {
            // If merged is empty or no overlap
            if (merged.isEmpty() || merged.get(merged.size() - 1).get(1) < interval.get(0)) {
                merged.add(new ArrayList<>(interval));
            } 
            // If overlap, merge intervals
            else {
                List<Integer> last = merged.get(merged.size() - 1);
                last.set(1, Math.max(last.get(1), interval.get(1)));
            }
        }
        return merged;
    }
}