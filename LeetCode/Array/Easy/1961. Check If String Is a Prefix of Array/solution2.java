//Approach-1 (Brute Force)
//T.C : O(m+n), where n = s.length() and m = total length of all words.
//S.C : O(m+n)
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder check = new StringBuilder();

        for (String word : words) {
            check.append(word);

            if (check.toString().equals(s))
                return true;
        }

        return false;
    }
}