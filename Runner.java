package KattisPhoneListProblem;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;


public class Runner {
    public static void main(String[] args) throws NumberFormatException, IOException {
        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));

        Integer T = 0;
        T = Integer.parseInt(r.readLine());

        for (int t = 0; t < T; t++) {
            TrieTree trie = new TrieTree();
            Set<String> words = new HashSet<>();
            boolean isConsistent = true;
            Integer n = Integer.parseInt(r.readLine());

            for (int i = 0; i < n; i++) {
                String line = r.readLine();
                words.add(line);
                trie.insert(line);
            }

            for (String word : words) {
                if (trie.isPrefix(word)) {
                    isConsistent = false;
                    System.out.println("NO");
                    break;
                }
            }

            if (isConsistent) {
                System.out.println("YES");
            }
        }
    }
}
