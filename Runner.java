package KattisPhoneListProblem;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;


public class Runner {
    public static void main(String[] args) throws NumberFormatException, IOException, InterruptedException {
        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));

        Integer T = Integer.parseInt(r.readLine());

        for (int t = 0; t < T; t++) {                               // For each test case
            TrieTree trie = new TrieTree();
            List<String> words = new ArrayList<>();
            Integer n = Integer.parseInt(r.readLine());
            ThreadMutable tm = new ThreadMutable();

            for (int i = 0; i < n; i++) {                           // For each word in test case
                String line = r.readLine();
                words.add(line);
                trie.insert(line);
            }

            int rest = words.size()%4;

            for (int x = 0; x < words.size()/4; x++) {              // For every 4 words
                int X = x;

                Thread t1 = new Thread(() -> {
                        if (trie.isPrefix(words.get(X*4))) {
                            tm.isConsistent = false;
                        }
                });
                Thread t2 = new Thread(() -> {
                        if (trie.isPrefix(words.get(X*4 + 1))) {
                            tm.isConsistent = false;
                        }
                });
                Thread t3 = new Thread(() -> {
                        if (trie.isPrefix(words.get(X*4 + 2))) {
                            tm.isConsistent = false;
                        }
                });
                Thread t4 = new Thread(() -> {
                        if (trie.isPrefix(words.get(X*4 + 3))) {
                            tm.isConsistent = false;
                        }
                });

                t1.join();
                t2.join();
                t3.join();
                t4.join();

                if (!tm.isConsistent) {
                    rest = 0;
                    System.out.println("NO");
                    break;
                }
            }
            
            for (int i = rest; i > 0; i--) {              // For each word thats left over (0 <= i <= 3)
                String word = words.get(words.size() - i);
                if (trie.isPrefix(word)) {
                    tm.isConsistent = false;
                    System.out.println("NO");
                    break;
                }

            }
            if (tm.isConsistent) {
                System.out.println("YES");
            }
        }
    }
}