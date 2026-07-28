//package day5;

public class BooleanSearch {
     TrieNode current = root;
     for (int i = 0; i < word.length(); i++) { 
        int index = word.charAt(i) - 'a'; 
        if (current.children[index] == null) { 
            current = current.children[index];     }
             return current.isEnd; } 
    

      

                                              
}
