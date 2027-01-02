# 1209. Remove All Adjacent Duplicates in String II

**Language:** Java

## Difficulty

Medium

## Topics

- String
- use of pairs
- Stack

## Problem Statement
You are given a string s and an `integer k`, a k `duplicate removal` consists of choosing `k adjacent` and equal letters from s and removing them, causing the left and the right side of the deleted substring to concatenate together.

We repeatedly make k duplicate removals on s until we no longer can.

Return the final string after all such duplicate removals have been made. It is guaranteed that the answer is unique.

 
 ## Approach
1. create a pair to store the character and its frequency and also we will be needing the stack .
2. Traverse   :
	 - check the current character with the top of the stack if it is same then increament the frequency
	 - - if the frequency count is equal to the k then pop the character from the stack 
     - else push the element with the initial frequency count i.e. 1 
3. Use the StringBuilder to reconstruct the string reverse it  convert it to string 
4. Return the String 
## Complexity Analysis
- **Time Complexity:** O(n)
- **Space Complexity:** O(n)

## Java Solution

See `Solution.java` for the complete implementation.
