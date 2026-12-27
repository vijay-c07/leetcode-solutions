# 1047. Remove All Adjacent Duplicates In String

**Language:** Java

## Difficulty

Easy

## Topics

- String 
- Stack 

## Problem Statement

You are given a string s consisting of lowercase English letters. A duplicate removal consists of choosing two adjacent and equal letters and removing them.

We repeatedly make duplicate removals on s until we no longer can.

Return the final string after all such duplicate removals have been made. It can be proven that the answer is uni

## Approach

 - Initialize an empty Stack<Character> to keep track of characters that do not have adjacent matches so far.
 - Convert the input string s into a char array and iterate through each character.
 - For each character:	
      -  Check if the stack is not empty and its top element (peek()) matches the current character.
	  - If they match, pop the top character from the stack to remove the adjacent duplicate pair.
	  - Otherwise, push the current character onto the stack.
-  Initialize a StringBuilder and pop all remaining characters from the stack into it.
-  Reverse the StringBuilder (since popping from a stack outputs characters in reverse order) and convert it back to a String.


## Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(n)

## Java Solution

See `Solution.java` for the complete implementation.