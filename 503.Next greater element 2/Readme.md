# 503.Next greater Element 2 

**Language:** Java

## Difficulty

Medium

## Topics

- array
- Stack

## Problem Statement
Given a circular integer array `nums` (i.e., the next element of nums[nums.length - 1] is nums[0]), return the next greater number for every element in nums.

The `next greater number of a number x` is the first greater number to its traversing-order next in the array, which means you could search circularly to find its next greater number. If it doesn't exist, return -1 for this number.
 
1. Create an empty stack st to keep track of potential next greater elements, and initialize a result array arr of the same length N as nums.
2. Traverse the array backward twice (from 2 * N - 2 down to 0) to simulate circular behavior using nums[i % N]:
	• Pop smaller/equal elements: While the stack is not empty and the top element is less than or equal to the current element (st.peek() <= current), pop elements from the stack.
	• Record answer: When in the first pass (i < N), if the stack is empty, set arr[i] to -1; otherwise, set arr[i] to st.peek().
	• Push current: Push current onto the stack.
2. Return the result array arr.

## Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(n)

## Java Solution

See `Solution.java` for the complete implementation.