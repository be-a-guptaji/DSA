/*
LeetCode Problem: https://leetcode.com/problems/russian-doll-envelopes/

Question: 354. Russian Doll Envelopes

Problem Statement: You are given a 2D array of integers envelopes where envelopes[i] = [wi, hi] represents the width and the height of an envelope.

One envelope can fit into another if and only if both the width and height of one envelope are greater than the other envelope's width and height.

Return the maximum number of envelopes you can Russian doll (i.e., put one inside the other).

Note: You cannot rotate an envelope.

 

Example 1:

Input: envelopes = [[5,4],[6,4],[6,7],[2,3]]
Output: 3
Explanation: The maximum number of envelopes you can Russian doll is 3 ([2,3] => [5,4] => [6,7]).
Example 2:

Input: envelopes = [[1,1],[1,1],[1,1]]
Output: 1
 

Constraints:

1 <= envelopes.length <= 10^5
envelopes[i].length == 2
1 <= wi, hi <= 10^5
*/

/*
Approach: Sort + LIS via Binary Search (Patience Sorting)
Goal:
- Find the maximum number of envelopes that can be
  nested, where both width and height must be
  strictly larger than the enclosed envelope.
Core Idea:
- Sort by width ascending. For equal widths, sort height
  descending, so envelopes of the same width cannot form
  an increasing height sequence together.
- The problem then reduces to the longest strictly
  increasing subsequence (LIS) on heights.
- Keep a tails array: dp[k] = smallest possible tail
  height of an increasing subsequence of length k + 1.
  Binary search finds the first tail >= height, which is
  replaced; if none exists, the LIS grows by one.
Algorithm Steps:
1. Sort by (width asc, height desc).
2. For each envelope height h:
   a. Binary search dp[0..length) for h.
   b. If not found, convert the result to the insertion
      point: -(index + 1).
   c. Set dp[index] = h.
   d. If index == length, increment length.
3. Return length.
Time Complexity:
- O(n log n)
sorting plus n binary searches at O(log n) each.
Space Complexity:
- O(n)
dp array.
Result:
- Returns the maximum number of nestable envelopes.
*/

package DynamicProgramming.Hard;

import java.util.Arrays;

// Solution Class
class Solution {
  // Method to find the maximum number of envelopes you can Russian doll
  public int maxEnvelopes(int[][] envelopes) {
    // Sort the envelopes array
    Arrays.sort(envelopes, (a, b) -> {
      if (a[0] == b[0]) {
        return Integer.compare(b[1], a[1]);
      }
      return Integer.compare(a[0], b[0]);
    });

    // Initialize the dp array
    int[] dp = new int[envelopes.length];

    // Initialize the length of the variable
    int length = 0;

    // Iterate over the envelopes array
    for (int[] envelope : envelopes) {
      // Get the heigth of the envelope
      int height = envelope[1];

      // Get the index of the height
      int index = Arrays.binarySearch(dp, 0, length, height);

      // If index is negative then update the index variable
      if (index < 0) {
        index = -(index + 1);
      }

      // Update the dp[index]
      dp[index] = height;

      // If index is equal to length then increment the length
      if (index == length) {
        length++;
      }
    }

    // Return the length
    return length;
  }
}

public class _354_Russian_Doll_Envelopes {
  // Main method to test maxEnvelopes
  public static void main(String[] args) {
    int[][] envelopes = new int[][] { { 5, 4 }, { 6, 4 }, { 6, 7 }, { 2, 3 } };

    int result = new Solution().maxEnvelopes(envelopes);

    System.out.println("The maximum number of envelopes you can Russian doll is : " + result);
  }
}