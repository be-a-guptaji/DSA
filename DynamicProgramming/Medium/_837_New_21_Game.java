/*
LeetCode Problem: https://leetcode.com/problems/new-21-game/

Question: 837. New 21 Game

Problem Statement: Alice plays the following game, loosely based on the card game "21".

Alice starts with 0 points and draws numbers while she has less than k points. During each draw, she gains an integer number of points randomly from the range [1, maxPts], where maxPts is an integer. Each draw is independent and the outcomes have equal probabilities.

Alice stops drawing numbers when she gets k or more points.

Return the probability that Alice has n or fewer points.

Answers within 10-5 of the actual answer are considered accepted.

Example 1:
Input: n = 10, k = 1, maxPts = 10
Output: 1.00000
Explanation: Alice gets a single card, then stops.

Example 2:
Input: n = 6, k = 1, maxPts = 10
Output: 0.60000
Explanation: Alice gets a single card, then stops.
In 6 out of 10 possibilities, she is at or below 6 points.

Example 3:
Input: n = 21, k = 17, maxPts = 10
Output: 0.73278

Constraints:
0 <= k <= n <= 10^4
1 <= maxPts <= 10^4
*/

/*
Approach: Top-down Memoized DP with Sliding-window Recurrence
Goal:
- Alice starts at 0 points and draws a uniform number
  in [1, maxPts] while her score is below k.
  Return the probability her final score is <= n.
Core Idea:
- dfs(s) = probability of ending with score <= n,
  starting from score s.
- Terminal states: s >= k stops drawing; the result
  is 1 if s <= n, else 0.
- Direct recurrence: dfs(s) = (1 / maxPts) *
  sum of dfs(s + 1 .. s + maxPts), which is O(maxPts)
  per state.
- Sliding-window identity: the sums for s and s + 1
  overlap, giving
  dfs(s) = dfs(s + 1)
         - (dfs(s + 1 + maxPts) - dfs(s + 1)) / maxPts
  which is O(1) per state.
- Closed-form seed at s = k - 1: every draw lands in
  [k, k - 1 + maxPts], and it is valid when <= n, so
  dfs(k - 1) = min(n - k + 1, maxPts) / maxPts.
Algorithm Steps:
1. If s == k - 1, return min(n - k + 1, maxPts) / maxPts.
2. If s > n, return 0.0.
3. If s >= k, return 1.0.
4. Return dp[s] if already computed.
5. Compute dp[s] with the sliding-window identity,
   cache and return it.
Time Complexity:
- O(k)
each score below k is computed once with O(1) work.
Space Complexity:
- O(k + maxPts)
dp array plus O(k) recursion depth.
Result:
- Returns the probability that Alice's final score
  is at most n.
*/

package DynamicProgramming.Medium;

import java.util.Arrays;

// Solution Class
class Solution {
  // Method to find the probability that Alice has n or fewer points
  public double new21Game(int n, int k, int maxPts) {
    // Initialize the dp array
    double[] dp = new double[k + maxPts];

    // Fill the dp array
    Arrays.fill(dp, -1.0);

    // Return the recursive dfs call
    return this.dfs(0, n, k, maxPts, dp);
  }

  // Helper method for the dfs
  private double dfs(int score, int n, int k, int maxPts, double[] dp) {
    if (score == k - 1) {
      return Math.min(n - k + 1, maxPts) / (double) maxPts;
    } else if (score > n) {
      return 0.0;
    } else if (score >= k) {
      return 1.0;
    } else if (dp[score] != -1.0) {
      return dp[score];
    } else {
      dp[score] = dfs(score + 1, n, k, maxPts, dp);
      dp[score] -= (dfs(score + 1 + maxPts, n, k, maxPts, dp) - dfs(score + 1, n, k,
          maxPts, dp)) / maxPts;
      return dp[score];
    }
  }
}

public class _837_New_21_Game {
  // Main method to test new21Game
  public static void main(String[] args) {
    int n = 10;
    int k = 10;
    int maxPts = 10;

    double result = new Solution().new21Game(n, k, maxPts);

    System.out.println("The probability that Alice has n or fewer points is : " + result);
  }
}