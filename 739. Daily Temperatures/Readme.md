# 739.Daily Temperatures
**Language:** Java

## Difficulty

Medium

## Topics

- array
- Stack

## Problem Statement
Given an array of integers temperatures represents the daily temperatures, return an array answer such that `answer[i]` is the number of days you have to `wait` after the ith day to get a `warmer temperature`. If there is `no future day` for which this is possible, `keep answer[i] == 0 `instead.

 ## Approach 
1. Create an empty stack st to keep track of potential warmer  elements, and initialize a result array arr of the same length N as nums.
2. Traverse the array backward  (from  N - 1 down to 0) 
	• Pop smaller elements: While the stack is not empty and the top element is less than to the current temp , pop elements from the stack.
	• Record answer: When in the first pass (i < N), if the stack is empty, set arr[i] to 0; otherwise, set st.peek()-i.
	• Push current: Push current temp index onto the stack.
2. Return the result array arr.

## Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(n)

## Java Solution

See `Solution.java` for the complete implementation.