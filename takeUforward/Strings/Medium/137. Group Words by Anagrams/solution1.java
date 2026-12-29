import java.util.*;

class Solution {

    // Method to group anagrams
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();  // Hash map to store groups of anagrams
        
        // Loop through each word in the input array
        for (String word : strs) {
            int[] freq = new int[26];  // Frequency array for storing letter counts (26 lowercase English letters)
            
            // Count the frequency of each character in the word
            for (char c : word.toCharArray()) {
                freq[c - 'a']++;
            }
            
            // Create a key based on the frequency array
            StringBuilder key = new StringBuilder();
            for (int count : freq) {
                key.append('#').append(count);  // Append frequency count with a separator
            }
            
            // Group words with the same frequency pattern
            groups.putIfAbsent(key.toString(), new ArrayList<>());
            groups.get(key.toString()).add(word);
        }
        
        // Return the grouped anagrams as a list of lists
        return new ArrayList<>(groups.values());
    }
}