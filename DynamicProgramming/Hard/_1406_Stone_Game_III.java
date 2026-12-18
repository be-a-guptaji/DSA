/*
LeetCode Problem: https://leetcode.com/problems/stone-game-iii/

Question: 1406. Stone Game III

Problem Statement: Alice and Bob continue their games with piles of stones. There are several stones arranged in a row, and each stone has an associated value which is an integer given in the array stoneValue.

Alice and Bob take turns, with Alice starting first. On each player's turn, that player can take 1, 2, or 3 stones from the first remaining stones in the row.

The score of each player is the sum of the values of the stones taken. The score of each player is 0 initially.

The objective of the game is to end with the highest score, and the winner is the player with the highest score and there could be a tie. The game continues until all the stones have been taken.

Assume Alice and Bob play optimally.

Return "Alice" if Alice will win, "Bob" if Bob will win, or "Tie" if they will end the game with the same score.

Example 1:
Input: stoneValue = [1,2,3,7]
Output: "Bob"
Explanation: Alice will always lose. Her best move will be to take three piles and the score become 6. Now the score of Bob is 7 and Bob wins.

Example 2:
Input: stoneValue = [1,2,3,-9]
Output: "Alice"
Explanation: Alice must choose all the three piles at the first move to win and leave Bob with negative score.
If Alice chooses one pile her score will be 1 and the next move Bob's score becomes 5. In the next move, Alice will take the pile with value = -9 and lose.
If Alice chooses two piles her score will be 3 and the next move Bob's score becomes 3. In the next move, Alice will take the pile with value = -9 and also lose.
Remember that both play optimally so here Alice will choose the scenario that makes her win.

Example 3:
Input: stoneValue = [1,2,3,6]
Output: "Tie"
Explanation: Alice cannot win this game. She can end the game in a draw if she decided to choose all the first three piles, otherwise she will lose.

Constraints:
1 <= stoneValue.length <= 5 * 10^4
-1000 <= stoneValue[i] <= 1000
*/

/*
Approach: Top-down Memoized DP on Score Difference
Goal:
- Two players alternately take 1 to 3 stones from the
  front of a row. Each plays optimally to maximize their
  own total. Return "Alice" if she wins, "Bob" if he
  wins, or "Tie".
Core Idea:
- dfs(i) = best (current player's score - opponent's
  score) obtainable from stones i..n-1.
- If the current player takes stones i..j (1 to 3 of
  them) for a sum of total, the opponent then faces
  dfs(j + 1), so the net difference is
  total - dfs(j + 1).
- Take the max over the three choices; memoize per index.
- Using the difference removes the need to track whose
  turn it is.
- The sign of dfs(0) decides the winner: > 0 Alice,
  < 0 Bob, 0 Tie.
Algorithm Steps:
1. If index >= n, return 0.
2. Return dp[index] if already computed.
3. For i from index to min(index + 3, n) - 1:
   - total += stoneValue[i].
   - result = max(result, total - dfs(i + 1)).
4. Cache and return result.
5. Map dfs(0) to "Alice", "Bob", or "Tie".
Time Complexity:
- O(n)
n states, each with at most 3 transitions.
Space Complexity:
- O(n)
dp array plus recursion stack.
Result:
- Returns the winner under optimal play, or "Tie".
*/

package DynamicProgramming.Hard;

import java.util.Arrays;

// Solution Class
class Solution {
  // Method to find the winning player name
  public String stoneGameIII(int[] stoneValue) {
    // Initialize the dp array
    int[] dp = new int[stoneValue.length];

    // Fill the dp array to Integer.MIN_VALUE
    Arrays.fill(dp, Integer.MIN_VALUE);

    // Return the condition
    return this.dfs(0, stoneValue, dp) == 0 ? "Tie" : this.dfs(0, stoneValue, dp) > 0 ? "Alice" : "Bob";
  }

  // Helper method for the dfs method
  private int dfs(int index, int[] stoneValue, int[] dp) {
    // If index is out of bound then return zero
    if (index >= stoneValue.length) {
      return 0;
    }

    // If dp[index] is not Integer.MIN_VALUE then return dp[index]
    if (dp[index] != Integer.MIN_VALUE) {
      return dp[index];
    }

    // Initialize the result variable
    int result = Integer.MIN_VALUE;

    // Iterate over the stoneValue array
    for (int i = index, total = 0; i < Math.min(index + 3, stoneValue.length); i++) {
      // Udpate the total value
      total += stoneValue[i];

      // Update the result
      result = Math.max(total - this.dfs(i + 1, stoneValue, dp), result);
    }

    // Update the dp[index] and return then result
    return dp[index] = result;
  }
}

public class _1406_Stone_Game_III {
  // Main method to test stoneGameIII
  public static void main(String[] args) {
    int[] stoneValue = new int[] {};

    String result = new Solution().stoneGameIII(stoneValue);

    System.out.println("The winning player name is : " + result);
  }
}