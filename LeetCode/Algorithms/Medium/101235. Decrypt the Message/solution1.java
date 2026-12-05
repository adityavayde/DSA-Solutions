class Solution {
    public String decryptMessage(String s) {
        
        StringBuilder ans = new StringBuilder();

        String[] tokens = s.split(" ");

        for(String token : tokens) {
            
            int hashIndex = token.indexOf('#');

            String word = token.substring(0, hashIndex);

            int key = Integer.parseInt(token.substring(hashIndex + 1));

            key = key % 26;

            for(int i = 0; i < word.length(); i++) {

                char ch = word.charAt(i);

                char decrypted = (char) ('a' + (ch - 'a' - key + 26) % 26);

                ans.append(decrypted);
            }

            ans.append(" ");
        }

        ans.setLength(ans.length() - 1);

        return ans.toString();
    }
}