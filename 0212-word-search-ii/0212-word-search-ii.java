
import java.util.*;

class Solution {

    // TrieNode class
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
    }

    // Main method
    public List<String> findWords(char[][] board, String[] words) {

        TrieNode root = new TrieNode();
        List<String> result = new ArrayList<>();

        // Build Trie
        for (String word : words) {

            TrieNode node = root;

            for (char ch : word.toCharArray()) {

                int index = ch - 'a';

                if (node.children[index] == null) {
                    node.children[index] = new TrieNode();
                }

                node = node.children[index];
            }

            node.word = word;
        }

        // Start DFS from every cell
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {

                dfs(board, i, j, root, result);
            }
        }

        return result;
    }

    // DFS method
    private void dfs(char[][] board, int r, int c,
                     TrieNode node, List<String> result) {

        // Boundary check
        if (r < 0 || c < 0 ||
            r >= board.length || c >= board[0].length) {
            return;
        }

        char ch = board[r][c];

        // Check visited or missing Trie path
        if (ch == '#' || node.children[ch - 'a'] == null) {
            return;
        }

        node = node.children[ch - 'a'];

        // Word found
        if (node.word != null) {
            result.add(node.word);
            node.word = null;
        }

        // Mark visited
        board[r][c] = '#';

        // Explore four directions
        dfs(board, r + 1, c, node, result);
        dfs(board, r - 1, c, node, result);
        dfs(board, r, c + 1, node, result);
        dfs(board, r, c - 1, node, result);

        // Backtracking
        board[r][c] = ch;
    }
}

