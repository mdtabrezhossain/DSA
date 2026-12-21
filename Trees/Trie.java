class Trie {
    Node root;

    Trie() {
        root = new Node();
    }

    void insert(String word) {
        Node current = root;

        for (char c : word.toCharArray()) {
            int i = c - 'a';

            if (current.children[i] == null) {
                Node child = new Node();
                child.value = c;
                current.children[i] = child;
            }

            current = current.children[i];
        }

        current.isEndOfWord = true;
    }

    boolean search(String word) {
        Node current = root;

        for (char c : word.toCharArray()) {
            int i = c - 'a';

            if (current.children[i] == null)
                return false;

            current = current.children[i];
        }

        return current.isEndOfWord;
    }

    boolean startsWith(String text) {
        Node current = root;

        for (char c : text.toCharArray()) {
            int i = c - 'a';

            if (current.children[i] == null)
                return false;

            current = current.children[i];
        }

        return true;
    }
}

class Node {
    char value;
    Node[] children;
    boolean isEndOfWord;

    Node() {
        this.children = new Node[26];
        this.isEndOfWord = false;
    }
}