/*
LeetCode Problem: https://leetcode.com/problems/best-team-with-no-conflicts/

Question: 1626. Best Team With No Conflicts

Problem Statement: You are the manager of a basketball team. For the upcoming tournament, you want to choose the team with the highest overall score. The score of the team is the sum of scores of all the players in the team.

However, the basketball team is not allowed to have conflicts. A conflict exists if a younger player has a strictly higher score than an older player. A conflict does not occur between players of the same age.

Given two lists, scores and ages, where each scores[i] and ages[i] represents the score and age of the ith player, respectively, return the highest overall score of all possible basketball teams.

Example 1:
Input: scores = [1,3,5,10,15], ages = [1,2,3,4,5]
Output: 34
Explanation: You can choose all the players.

Example 2:
Input: scores = [4,5,6,5], ages = [2,1,2,1]
Output: 16
Explanation: It is best to choose the last 3 players. Notice that you are allowed to choose multiple people of the same age.

Example 3:
Input: scores = [1,2,3,5], ages = [8,9,10,1]
Output: 6
Explanation: It is best to choose the first 3 players. 

Constraints:
1 <= scores.length, ages.length <= 1000
scores.length == ages.length
1 <= scores[i] <= 10^6
1 <= ages[i] <= 1000
*/

/*
Approach: Sort + Max Segment Tree over Compressed Ages (LIS-style DP)
Goal:
- Choose a team maximizing total score such that no
  younger player has a strictly higher score than an
  older player.
Core Idea:
- Sort players by (score asc, age asc). Then for each
  player i, a team ending at i is valid exactly when
  all other chosen earlier players have age <= age[i].
- dp[i] = score[i] + max(dp[j]) over earlier j with
  age[j] <= age[i]. This is a non-decreasing
  subsequence on ages, weighted by score.
- Ages are compressed to ranks, and a max segment tree
  over ranks answers "best dp among ages <= current"
  in O(log n), replacing the O(n) scan.
- Players with equal scores are handled correctly by
  the age-ascending tiebreak.
Algorithm Steps:
1. Build pairs {score, age}; sort by score then age.
2. Collect unique ages, map each to a rank.
3. For each pair in order:
   a. res = segtree.query(0, rank(age)).
   b. dp[i] = res + score.
   c. segtree.update(rank(age), dp[i]).
   d. result = max(result, dp[i]).
4. Return result.
Time Complexity:
- O(n log n)
sorting plus n queries and updates at O(log n).
Space Complexity:
- O(n)
pairs, dp, rank map, and segment tree.
Result:
- Returns the highest total score of a conflict-free
  team.
*/

package DynamicProgramming.Medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.TreeSet;

// Solution Class
class Solution {
  // Method to find the highest overall score of all possible basketball teams
  public int bestTeamScore(int[] scores, int[] ages) {
    // Initialize the size variable
    int size = scores.length;

    // Initialize the pair variable
    int[][] pairs = new int[size][2];

    // Fill the pairs
    for (int i = 0; i < size; i++) {
      pairs[i][0] = scores[i];
      pairs[i][1] = ages[i];
    }

    // Sort the pairs array
    Arrays.sort(pairs, (a, b) -> a[0] == b[0] ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]));

    // Initialize the dp array
    int[] dp = new int[size];

    // Fill the dp array
    for (int i = 0; i < size; i++) {
      dp[i] = pairs[i][0];
    }

    // Initialize the tree set
    TreeSet<Integer> uniqueAgesSet = new TreeSet<>();

    // Fill the uniqueAgesSet
    for (int[] pair : pairs) {
      uniqueAgesSet.add(pair[1]);
    }

    // Initialize the array list
    ArrayList<Integer> uniqueAges = new ArrayList<>(uniqueAgesSet);

    // Initialize the hashmap
    HashMap<Integer, Integer> ageId = new HashMap<>();

    // Fill the hashmap
    for (int i = 0; i < uniqueAges.size(); i++) {
      ageId.put(uniqueAges.get(i), i);
    }

    // Initialize the segment tree
    SegmentTree segtree = new SegmentTree(uniqueAges.size());

    // Initialzie the result variable
    int result = 0;

    // Iterate over the dp array
    for (int i = 0; i < size; i++) {
      int maxScore = pairs[i][0];
      int maxAge = pairs[i][1];
      int index = ageId.get(maxAge);
      int res = segtree.query(0, index);

      // Update the dp[i]
      dp[i] = res + maxScore;

      // Update the segment tree
      segtree.update(index, dp[i]);
      // Update the result
      result = Math.max(result, dp[i]);
    }

    // Return the result
    return result;
  }

  // Helper class for the segment tree
  private class SegmentTree {
    // Initialize the size variable
    private int size;

    // Initialize the tree array
    private final int[] tree;

    // Constructor
    public SegmentTree(int n) {
      // Initialize the size variable
      this.size = n;

      // Compute the new size
      while ((this.size & (this.size - 1)) != 0) {
        this.size++;
      }

      // Initialize the tree array
      this.tree = new int[this.size << 1];
    }

    // Helper method to update the segment tree
    public void update(int index, int value) {
      // Initialize the position variable
      int position = this.size + index;

      // Update the tree[position]
      this.tree[position] = Math.max(this.tree[position], value);

      // Update the position variable
      position >>= 1;

      // Update the tree array
      while (position >= 1) {
        // Update the tree[position]
        this.tree[position] = Math.max(this.tree[position << 1], this.tree[position << 1 | 1]);

        // Update the position variable
        position >>= 1;
      }
    }

    // Helper method for the query
    public int query(int left, int right) {
      // Initialize the result variable
      int result = 0;

      // Update the left and right variable
      left += this.size;
      right += this.size + 1;

      // Update the left and right variable
      while (left < right) {
        // Update the result
        if ((left & 1) == 1) {
          result = Math.max(this.tree[left++], result);
        }

        if ((right & 1) == 1) {
          result = Math.max(this.tree[--right], result);
        }

        // Update the left and right variable
        left >>= 1;
        right >>= 1;
      }

      // Return the result
      return result;
    }
  }
}

public class _1626_Best_Team_With_No_Conflicts {
  // Main method to test bestTeamScore
  public static void main(String[] args) {
    int[] scores = new int[] { 4, 5, 6, 5 };
    int[] ages = new int[] { 2, 1, 2, 1 };

    int result = new Solution().bestTeamScore(scores, ages);

    System.out.println("The highest overall score of all possible basketball teams is : " + result);
  }
}