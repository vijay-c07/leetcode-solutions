# 2.Valid Parantheses

**Language:** Java

## Difficulty

Easy

## Topics

- String 
- Stack

## Problem Statement
Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.

An input string is valid if:

Open brackets must be closed by the same type of brackets.
Open brackets must be closed in the correct order.
Every close bracket has a corresponding open bracket of the same type.
 
## Approach

Algorithm:
1. Create an empty stack to store opening brackets.
2. Iterate through the string character by character:
	• Opening bracket ((, {, [): Push it onto the stack.
	• Closing bracket (), }, ]): If the stack is empty or the top element doesn't match, return false; otherwise, pop the top element.
3. Return stack.isEmpty() at the end to verify all brackets were closed

## Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

## Java Solution

See `Solution.java` for the complete implementation.