class Solution {

    private void func(int sum, int element, List<Integer> current, int n, List<List<Integer>> ans) {
        if(sum == 0 && current.size() == n) {
            ans.add(new ArrayList<>(current));
            return;
        }

        if(sum < 0 || current.size() > n) {
            return;
        }

        element = current.isEmpty() ? 1 : current.get(current.size() - 1) + 1;

        for(int i = element; i <= 9; i++) {
            
            if(i <= sum) {
                current.add(i);
                func(sum - i, element, current, n, ans);
                current.remove(current.size() - 1);
            }
            else {
                break;
            }
        } 
    }

    public List<List<Integer>> combinationSum3(int k, int n) {

        List<List<Integer>> ans = new ArrayList<>();

        func(n, 0, new ArrayList<>(), k, ans);

        return ans;
    }
}