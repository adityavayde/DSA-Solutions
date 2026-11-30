class Solution {
    private boolean isPalindrome(String s, int left, int right) {

        while(left < right) {

            if(s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--; 
        }

        return true;
    }

    private void dfs(int index, String s, List<String> current, List<List<String>> ans) {

        if(index == s.length()) {
            ans.add(new ArrayList<>(current));
            return;
        }

        for(int i = index; i < s.length(); i++) {

            if(isPalindrome(s, index, i)) {

                current.add(s.substring(index, i + 1));

                dfs(i + 1, s, current, ans);

                current.remove(current.size() - 1);
            }
        }
    }

    public List<List<String>> partition(String s) {

        List<List<String>> ans = new ArrayList<>();

        dfs(0, s, new ArrayList<>(), ans);

        return ans;
    }
}