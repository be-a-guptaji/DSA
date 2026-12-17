/*
LeetCode Problem: https://leetcode.com/problems/stickers-to-spell-word/

Question: 691. Stickers to Spell Word

Problem Statement: We are given n different types of stickers. Each sticker has a lowercase English word on it.

You would like to spell out the given string target by cutting individual letters from your collection of stickers and rearranging them. You can use each sticker more than once if you want, and you have infinite quantities of each sticker.

Return the minimum number of stickers that you need to spell out target. If the task is impossible, return -1.

Note: In all test cases, all words were chosen randomly from the 1000 most common US English words, and target was chosen as a concatenation of two random words.

Example 1:
Input: stickers = ["with","example","science"], target = "thehat"
Output: 3
Explanation:
We can use 2 "with" stickers, and 1 "example" sticker.
After cutting and rearrange the letters of those stickers, we can form the target "thehat".
Also, this is the minimum number of stickers necessary to form the target string.

Example 2:
Input: stickers = ["notice","possible"], target = "basicbasic"
Output: -1
Explanation:
We cannot form the target "basicbasic" from cutting letters from the given stickers.

Constraints:
n == stickers.length
1 <= n <= 50
1 <= stickers[i].length <= 10
1 <= target.length <= 15
stickers[i] and target consist of lowercase English letters.
*/

/*
Approach: Top-down Memoized DFS over Remaining Target Multiset
Goal:
- Find the minimum number of stickers (each usable
  unlimited times, letters individually usable) needed
  to spell target, or -1 if impossible.
Core Idea:
- State = the multiset of letters still needed,
  encoded as a sorted string, so equal multisets share
  one memo entry.
- From a state, pick a sticker that contains the first
  (smallest) remaining letter. Some sticker in any
  optimal solution must cover it, so branching only on
  these stickers loses nothing and avoids permutations.
- Apply the sticker: subtract its letter counts from
  the needed counts, clamp at 0, and rebuild the sorted
  remainder.
- Unreachable states return Integer.MAX_VALUE.
Algorithm Steps:
1. Precompute a letter-count map per sticker; seed
   dp[""] = 0.
2. Sort target and call dfs(target).
3. In dfs(state):
   a. Return the cached value if present.
   b. Count letters in state.
   c. For each sticker containing state.charAt(0):
      - Build the sorted remainder after applying it.
      - cur = dfs(remainder); if MAX_VALUE, use
        MAX_VALUE - 1 to avoid overflow.
      - result = min(result, 1 + cur).
   d. Cache and return result.
4. Return -1 if dfs(target) is MAX_VALUE.
Time Complexity:
- O(2^t * s * t)
t = target length (at most 15 distinct remainders
as sub-multisets), s = number of stickers; each state
scans all stickers and rebuilds a remainder in O(t).
Space Complexity:
- O(2^t * t)
memo entries keyed by sorted remainder strings, plus
O(t) recursion depth.
Result:
- Returns the minimum sticker count, or -1.
*/

package DynamicProgramming.Hard;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

// Solution Class
class Solution {
  // Initialize the dp map
  private final HashMap<String, Integer> dp = new HashMap<>();

  // Initialize the Arraylist of map
  private final ArrayList<HashMap<Character, Integer>> stickerCount = new ArrayList<>();

  // Method to find the minimum number of stickers that you need to spell out
  // target
  public int minStickers(String[] stickers, String target) {
    // Initialize the base case of the dp
    this.dp.put("", 0);

    // Iterate over the stickers array
    for (String sticker : stickers) {
      // Initialize the map
      HashMap<Character, Integer> counter = new HashMap<>();

      // Iterate over the characters of sticker
      for (char ch : sticker.toCharArray()) {
        // Add the ch to the map
        counter.put(ch, counter.getOrDefault(ch, 0) + 1);
      }

      // Add the counters map to the stickerCount
      this.stickerCount.add(counter);
    }

    // Convert the target string to array
    char[] targetArray = target.toCharArray();

    // Sort the array
    Arrays.sort(targetArray);

    // Update the target array
    target = new String(targetArray);

    // Return the condition
    return this.dfs(target) == Integer.MAX_VALUE ? -1 : this.dfs(target);
  }

  // Helper method for the dfs
  private int dfs(String target) {
    // If dp has the target then return the result
    if (this.dp.containsKey(target)) {
      return this.dp.get(target);
    }

    // Initialize the map
    HashMap<Character, Integer> targetMap = new HashMap<>();

    // Iterate over the target
    for (char ch : target.toCharArray()) {
      // Add the ch to the map
      targetMap.put(ch, targetMap.getOrDefault(ch, 0) + 1);
    }

    // Initialize the result variable
    int result = Integer.MAX_VALUE;

    // Iterate over the stickerCount
    for (HashMap<Character, Integer> stickerMap : this.stickerCount) {
      // If map does not contain the target then skip the iteration
      if (!stickerMap.containsKey(target.charAt(0))) {
        continue;
      }

      // Initialize the stringbuilder
      StringBuilder remain = new StringBuilder();

      // Iterate over the targetMap
      for (HashMap.Entry<Character, Integer> entry : targetMap.entrySet()) {
        // Get the character from the entry
        char ch = entry.getKey();

        // Get the need characters
        int need = entry.getValue() - stickerMap.getOrDefault(ch, 0);

        // Make the remaining string
        for (int i = 0; i < Math.max(0, need); i++) {
          remain.append(ch);
        }
      }

      // Initialize the remainArray
      char[] remainArray = remain.toString().toCharArray();

      // Sort the remainArray
      Arrays.sort(remainArray);

      // Initialize the curren variable
      int current = this.dfs(new String(remainArray));

      // Update the current variable if current is Integer.MAX_VALUE
      if (current == Integer.MAX_VALUE) {
        current--;
      }

      // Update the result variable
      result = Math.min(result, 1 + current);
    }

    // Add the value to the dp array
    this.dp.put(target, result);

    // Return the result
    return result;
  }
}

public class _691_Stickers_to_Spell_Word {
  // Main method to test minStickers
  public static void main(String[] args) {
    String[] stickers = new String[] { "with", "example", "science" };
    String target = "thehat";

    int result = new Solution().minStickers(stickers, target);

    System.out.println("The minimum number of stickers that you need to spell out target is : " + result);
  }
}