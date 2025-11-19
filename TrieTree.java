package KattisPhoneListProblem;

import java.util.HashMap;
import java.util.Map;

public class TrieTree {
    TrieNode root = new TrieNode();
    
    public void insert(String prefix) {
        TrieNode node = root;
        for (Character c : prefix.toCharArray()) {
            if (!node.children.containsKey(c)) {
                TrieNode newNode = new TrieNode();
                node.children.put(c, newNode);                
            }
            node = node.children.get(c);
        }
    }


    public boolean isPrefix(String prefix) {
        TrieNode node = root;
        for (Character c : prefix.toCharArray()) {
            if (node.children.containsKey(c)) {
                node = node.children.get(c);
            } else {return false;}
        }
        if (!node.children.isEmpty()) {
            return true;
        } else {return false;}
    }

    private class TrieNode {
        private Map<Character, TrieNode> children = new HashMap<>();
    }
}

