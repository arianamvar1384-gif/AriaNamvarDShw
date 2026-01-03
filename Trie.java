class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEndOfWord;

    TrieNode() {
        isEndOfWord = false;
        for (int i = 0; i < 26; i++)
            children[i] = null;
    }
}

class Trie {
    TrieNode root = new TrieNode();

    // تبدیل رشته به lowercase
    String normalize(String word) {
        return word.toLowerCase();
    }

    // درج کلمه
    void insert(String word) {
        word = normalize(word);
        TrieNode current = root;

        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';

            if (index < 0 || index >= 26)
                continue; // کاراکتر غیرحرفی

            if (current.children[index] == null)
                current.children[index] = new TrieNode();

            current = current.children[index];
        }

        current.isEndOfWord = true;
    }

    // جستجوی کلمه
    boolean search(String word) {
        word = normalize(word);
        TrieNode current = root;

        for (int i = 0; i < word.length(); i++) {
            int index = word.charAt(i) - 'a';

            if (index < 0 || index >= 26)
                continue;

            if (current.children[index] == null)
                return false;

            current = current.children[index];
        }

        return current.isEndOfWord;
    }

    // بررسی وجود پیشوند
    boolean startsWith(String prefix) {
        prefix = normalize(prefix);
        TrieNode current = root;

        for (int i = 0; i < prefix.length(); i++) {
            int index = prefix.charAt(i) - 'a';

            if (index < 0 || index >= 26)
                continue;

            if (current.children[index] == null)
                return false;

            current = current.children[index];
        }

        return true;
    }
}
