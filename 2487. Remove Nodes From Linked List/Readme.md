# 2487.Remve Nodes From linked List

**Language:** Java

## Difficulty

Medium

## Topics

- Linkedlist
- Stack

## Problem Statement
You are given the `head` of a linked list.

`Remove` every node which has a `node` with a g`reater value` anywhere to the `right side` of it.

Return the `head` of the modified linked list.
 
 ## Approach
1. Create an empty stack st to keep track of potential next greater element.
2. Traverse the list  :
	• Pop smaller elements: While the stack is not empty and the top element is less than the current element (st.peek() < current), pop elements from the stack.
	• Push current: Push current onto the stack.
3. pop all the stack element and add to the list in reverse manner and return that list
## Complexity Analysis

- **Time Complexity:** O(n)
- **Space Complexity:** O(n)

## Java Solution

See `Solution.java` for the complete implementation.
