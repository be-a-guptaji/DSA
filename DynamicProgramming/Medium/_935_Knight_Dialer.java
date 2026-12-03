/*
LeetCode Problem: https://leetcode.com/problems/knight-dialer/

Question: 935. Knight Dialer

Problem Statement: The chess knight has a unique movement, it may move two squares vertically and one square horizontally, or two squares horizontally and one square vertically (with both forming the shape of an L). The possible movements of chess knight are shown in this diagram:

A chess knight can move as indicated in the chess diagram below:

We have a chess knight and a phone pad as shown below, the knight can only stand on a numeric cell (i.e. blue cell).

Given an integer n, return how many distinct phone numbers of length n we can dial.

You are allowed to place the knight on any numeric cell initially and then you should perform n - 1 jumps to dial a number of length n. All jumps should be valid knight jumps.

As the answer may be very large, return the answer modulo 10^9 + 7.

Example 1:
Input: n = 1
Output: 10
Explanation: We need to dial a number of length 1, so placing the knight over any numeric cell of the 10 cells is sufficient.

Example 2:
Input: n = 2
Output: 20
Explanation: All the valid number we can dial are [04, 06, 16, 18, 27, 29, 34, 38, 40, 43, 49, 60, 61, 67, 72, 76, 81, 83, 92, 94]

Example 3:
Input: n = 3131
Output: 136006598
Explanation: Please take care of the mod.

Constraints:
1 <= n <= 5000
*/

/*
Approach: Precomputed DP over Phone Pad Knight Moves
Goal:
- Count distinct phone numbers of length n that a
  chess knight can dial on the phone keypad, starting
  from any digit.
Core Idea:
- dp[i][d] = number of valid sequences of length i + 1
  that end on digit d.
- Base: sequences of length 1 end on any digit, so
  dp[0][d] = 1 for all d.
- Transition: dp[i][d] = sum of dp[i - 1][p] over every
  digit p from which a knight move reaches d. The
  knight-move graph is symmetric, so predecessors
  equal successors.
- Digit 5 is unreachable by knight moves, so
  dp[i][5] = 0 for i >= 1.
- Precompute rows for all lengths up to 5000 on the
  first call, so every query becomes one 10-element
  sum.
Algorithm Steps:
1. On the first call, fill dp[0] with 1s.
2. For i from 1 to 4999, fill dp[i][d] using the
   knight-move neighbor lists, modulo 1e9 + 7.
3. For a query n, sum dp[n - 1][0..9] modulo 1e9 + 7.
Time Complexity:
- O(1) per query after an O(5000 * 10) precomputation.
Space Complexity:
- O(5000 * 10) = O(1)
fixed-size table.
Result:
- Returns the count of dialable numbers of length n,
  modulo 1e9 + 7.
*/

package DynamicProgramming.Medium;

import java.util.Arrays;

// Solution Class
class Solution {
  // Initialize the dp matrix for the memoization
  private final int[][] dp = new int[5000][10];

  // Initialize the boolean variable for the hasRunOneTime
  private boolean hasRunOneTime = false;

  // Method to find many distinct phone numbers of length n we can dial
  public int knightDialer(int n) {
    // If its hasRunOneTime is false then run it
    if (!hasRunOneTime) {
      // Filp the boolean flag
      hasRunOneTime = true;

      // Initialize the mod variable
      int mod = 1_000_000_007;

      // Fill the base value of the dp
      Arrays.fill(dp[0], 1);

      // Fill the dp array
      for (int i = 1; i < 5000; i++) {
        dp[i][0] = (dp[i - 1][4] + dp[i - 1][6]) % mod;
        dp[i][1] = (dp[i - 1][6] + dp[i - 1][8]) % mod;
        dp[i][2] = (dp[i - 1][7] + dp[i - 1][9]) % mod;
        dp[i][3] = (dp[i - 1][4] + dp[i - 1][8]) % mod;
        dp[i][4] = ((dp[i - 1][0] + dp[i - 1][3]) % mod + dp[i - 1][9]) % mod;
        dp[i][5] = 0;
        dp[i][6] = ((dp[i - 1][0] + dp[i - 1][1]) % mod + dp[i - 1][7]) % mod;
        dp[i][7] = (dp[i - 1][2] + dp[i - 1][6]) % mod;
        dp[i][8] = (dp[i - 1][1] + dp[i - 1][3]) % mod;
        dp[i][9] = (dp[i - 1][2] + dp[i - 1][4]) % mod;
      }
    }

    // Get the result variable
    int result = 0;

    // Get the array from the dp array
    int[] array = dp[n - 1];

    // Add the result variable
    for (int i = 0; i < 10; i++) {
      result = (result + array[i]) % 1_000_000_007;
    }

    // Return the result variable
    return result;
  }
}

public class _935_Knight_Dialer {
  // Main method to test knightDialer
  public static void main(String[] args) {
    int n = 3131;

    int result = new Solution().knightDialer(n);

    System.out.println("The many distinct phone numbers of length " + n + " we can dial is : " + result);
  }
}