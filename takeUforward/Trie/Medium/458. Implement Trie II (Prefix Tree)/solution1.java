class Trie {

    // TrieNode class to represent each node in the Trie
    private class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        int count = 0;  // Count of exact matches
        int prefixCount = 0;  // Count of words starting with this node
    }

    private TrieNode root;

    // Constructor to initialize the Trie
    public Trie() {
        root = new TrieNode();
    }

    // Inserts a word into the Trie
    public void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            if (!node.children.containsKey(c)) {
                node.children.put(c, new TrieNode());
            }
            node = node.children.get(c);
            node.prefixCount++;  // Increment prefix count
        }
        node.count++;  // Increment count for the word
    }

    // Returns the number of times a word was inserted
    public int countWordsEqualTo(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            if (!node.children.containsKey(c)) {
                return 0;  // Word not found
            }
            node = node.children.get(c);
        }
        return node.count;  // Return count of exact matches
    }

    // Returns the number of words starting with the given prefix
    public int countWordsStartingWith(String prefix) {
        TrieNode node = root;
        for (char c : prefix.toCharArray()) {
            if (!node.children.containsKey(c)) {
                return 0;  // No word starts with this prefix
            }
            node = node.children.get(c);
        }
        return node.prefixCount;  // Return the number of words passing through this node
    }

    // Removes a word from the Trie
    public void erase(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            if (!node.children.containsKey(c)) {
                return;  // Word not found
            }
            node = node.children.get(c);
            node.prefixCount--;  // Decrement prefix count
        }
        node.count--;  // Decrement the count for the word
    }
}