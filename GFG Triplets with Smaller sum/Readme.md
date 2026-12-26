# GFG PROBLEM Triplets smaller than sum 

**Language:** Java

## Difficulty

Medium

## Topics

- Array
- Two Pointers
- Sorting

## Problem Statement

Given an array `arr[]` of distinct integers and an integer sum, `count` the number of `unique triplets` of elements whose `sum is strictly less than sum`. A triplet is identified only by the three elements it contains, so different permutations of the same three elements are counted as one triplet.

## Approach

1. Sort the array.
2. Initialize the Count variable.
3. Do first addtion:
   - left=i+1;
   - right=arr.length-1
   - initial index
   -newSum=arr[i]+arr[left]+arr[right]
4. if the newSum is less than the sum this emplies the sum of the all the indices from the right would be definitly less than the targeted sum  thus, count =count + (right-left)
    - increament the left value 
5.if the newSum is not less than the sum than redunce newSum by considering the right but one  index i.e. right --

6. return count 
## Complexity Analysis

- **Time Complexity:** O(n sqr)
- **Space Complexity:** O(1)

## Java Solution


See `Solution.java`.