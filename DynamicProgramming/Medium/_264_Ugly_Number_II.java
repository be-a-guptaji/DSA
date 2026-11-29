/*
LeetCode Problem: https://leetcode.com/problems/ugly-number-ii/

Question: 264. Ugly Number II

Problem Statement: An ugly number is a positive integer whose prime factors are limited to 2, 3, and 5.

Given an integer n, return the nth ugly number.

Example 1:
Input: n = 10
Output: 12
Explanation: [1, 2, 3, 4, 5, 6, 8, 9, 10, 12] is the sequence of the first 10 ugly numbers.

Example 2:
Input: n = 1
Output: 1
Explanation: 1 has no prime factors, therefore all of its prime factors are limited to 2, 3, and 5.

Constraints:
1 <= n <= 1690
*/

/*
Approach: Min-Heap Generation with Duplicate Filtering
Goal:
- Find the nth ugly number, where an ugly number has
  only 2, 3, and 5 as prime factors (1 is ugly).
Core Idea:
- Every ugly number except 1 is a smaller ugly number
  multiplied by 2, 3, or 5.
- A min-heap always yields the smallest unprocessed
  candidate, so numbers are produced in ascending
  order.
- The same value can be generated through different
  paths (e.g. 6 = 2 * 3 = 3 * 2), so a seen set
  skips duplicates.
- Candidates are stored as long to avoid overflow
  when multiplying.
Algorithm Steps:
1. Push 1 into the min-heap.
2. While fewer than n ugly numbers are collected:
   a. Poll the smallest number.
   b. Skip it if already seen; otherwise mark it seen.
   c. Push number * 2, number * 3, number * 5.
   d. Append the number to the list.
3. Return the last element of the list.
Time Complexity:
- O(n log n)
each accepted number adds 3 heap entries, so the heap
holds O(n) items and each operation costs O(log n).
Space Complexity:
- O(n)
heap, seen set, and result list.
Result:
- Returns the nth ugly number.
*/

package DynamicProgramming.Medium;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.PriorityQueue;

// Solution Class
class Solution {
  // Method to find the nth ugly number
  public int nthUglyNumber(int n) {
    // Initialize the arraylist for the ugly number
    ArrayList<Integer> uglyNumberList = new ArrayList<>(n);

    // Initialize the set for the ugly number
    HashSet<Long> seen = new HashSet<>();

    // Initialize the priority queue
    PriorityQueue<Long> minHeap = new PriorityQueue<>();

    // Add one to the min heap
    minHeap.offer(1L);

    // Iterate until we have generated 1690 ugly numbers
    while (uglyNumberList.size() < n) {
      // Initialize the number from the minHeap
      long number = minHeap.poll();

      // If we have already seen the number then skip the iteration
      if (!seen.add(number)) {
        continue;
      }

      // Add the number multiplied by 2 to the minHeap
      minHeap.offer(number * 2);

      // Add the number multiplied by 3 to the minHeap
      minHeap.offer(number * 3);

      // Add the number multiplied by 5 to the minHeap
      minHeap.offer(number * 5);

      // Add the number to the uglyNumberList
      uglyNumberList.add((int) number);
    }

    // Return the uglyNumberList index
    return uglyNumberList.getLast();
  }
}

public class _264_Ugly_Number_II {
  // Main method to test nthUglyNumber
  public static void main(String[] args) {
    int n = 10;

    int result = new Solution().nthUglyNumber(n);

    System.out.println("The nth ugly number is : " + result);
  }
}