/*
LeetCode Problem: https://leetcode.com/problems/concatenated-words/

Question: 472. Concatenated Words

Problem Statement: Given an array of strings words (without duplicates), return all the concatenated words in the given list of words.

A concatenated word is defined as a string that is comprised entirely of at least two shorter words (not necessarily distinct) in the given array.

Example 1:
Input: words = ["cat","cats","catsdogcats","dog","dogcatsdog","hippopotamuses","rat","ratcatdogcat"]
Output: ["catsdogcats","dogcatsdog","ratcatdogcat"]
Explanation: "catsdogcats" can be concatenated by "cats", "dog" and "cats"; 
"dogcatsdog" can be concatenated by "dog", "cats" and "dog"; 
"ratcatdogcat" can be concatenated by "rat", "cat", "dog" and "cat".

Example 2:
Input: words = ["cat","dog","catdog"]
Output: ["catdog"]

Constraints:
1 <= words.length <= 10^4
1 <= words[i].length <= 30
words[i] consists of only lowercase English letters.
All the strings of words are unique.
1 <= sum(words[i].length) <= 10^5
*/

/*
Approach: Memoized DFS over Prefix/Suffix Splits
Goal:
- Return every word that is a concatenation of at least
  two shorter words from the same list.
Core Idea:
- For a word, try every split point. If the prefix is a
  dictionary word and the suffix is either a dictionary
  word or itself decomposable, the word is concatenated.
- Recursing only on the suffix is enough, since the
  prefix is required to be a plain dictionary word.
- The empty suffix (prefix equals the whole word) is
  rejected automatically, so a word never qualifies by
  matching itself.
- Memoize dfs(string) so each distinct suffix is
  resolved once.
Algorithm Steps:
1. Put all words in a HashSet.
2. For each word, call dfs(word); collect it if true.
3. In dfs(word):
   a. Return the cached value if present.
   b. For each split, prefix = first i chars and
      suffix = the rest.
   c. If prefix is in the set and (suffix is in the set
      or dfs(suffix) is true), cache true and return.
   d. Otherwise cache false and return.
Time Complexity:
- O(n * L^3)
n words of max length L; up to n * L distinct suffix
states, each trying L splits with O(L) string builds
and hashing.
Space Complexity:
- O(n * L^2)
set plus memo storing up to n * L suffix strings of
length up to L.
Result:
- Returns all concatenated words in the list.
*/

package DynamicProgramming.Hard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

// Solution Class
class Solution {
  // Method to find all the concatenated words in the given list of words
  public ArrayList<String> findAllConcatenatedWordsInADict(String[] words) {
    // Initialize the set for the words
    HashSet<String> wordsSet = new HashSet<>();

    // Add the words array to the set
    Collections.addAll(wordsSet, words);

    // Initialize the array list
    ArrayList<String> result = new ArrayList<>();

    // Initialize the map for the memoization
    HashMap<String, Boolean> dp = new HashMap<>();

    // Iterate over the words array
    for (String word : words) {
      if (this.dfs(word, wordsSet, dp)) {
        result.add(word);
      }
    }

    // Return the result array list
    return result;
  }

  // Helper method for the dfs
  private boolean dfs(String word, HashSet<String> wordsSet, HashMap<String, Boolean> dp) {
    // If we have the value in the dp then return the value
    if (dp.containsKey(word)) {
      return dp.get(word);
    }

    // Initialize the string builder
    StringBuilder prefix = new StringBuilder();
    StringBuilder suffix = new StringBuilder(word);

    // Iterate over the word array
    for (char ch : word.toCharArray()) {
      // Update the stringbuilder
      prefix.append(ch);
      suffix.deleteCharAt(0);

      // Check if we can made the word
      if (wordsSet.contains(prefix.toString())
          && (wordsSet.contains(suffix.toString()) || this.dfs(suffix.toString(), wordsSet, dp))) {
        // Set the dp value
        dp.put(word, true);

        // Return the ture
        return true;
      }
    }

    // Set the dp value
    dp.put(word, false);

    // Return the false in the end
    return false;
  }
}

public class _472_Concatenated_Words {
  // Main method to test findAllConcatenatedWordsInADict
  public static void main(String[] args) {
    String[] words = new String[] { "cat", "cats", "catsdogcats", "dog", "dogcatsdog", "hippopotamuses", "rat",
        "ratcatdogcat" };

    ArrayList<String> result = new Solution().findAllConcatenatedWordsInADict(words);

    System.out.println("All the concatenated words in the given list of words is : " + result);
  }
}