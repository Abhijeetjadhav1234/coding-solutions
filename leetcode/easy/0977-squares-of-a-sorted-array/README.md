# Squares of a Sorted Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer array `nums` sorted in  **non-decreasing**  order, return  *an array of  **the squares of each number**  sorted in non-decreasing order*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [-4,-1,0,3,10]
Output: [0,1,9,16,100]
Explanation: After squaring, the array becomes [16,1,0,9,100].
After sorting, it becomes [0,1,9,16,100].

```

 **Example 2:** 

```
Input: nums = [-7,-3,2,3,11]
Output: [4,9,9,49,121]

```

 

 **Constraints:** 

- 1 <= nums.length <= 104
- -104 <= nums[i] <= 104
- nums is sorted in non-decreasing order.

 

 **Follow up:**  Squaring each element and sorting the new array is very trivial, could you find an `O(n)` solution using a different approach?

## Solution

**Language:** Java  
**Runtime:** 647 ms (beats 5.11%)  
**Memory:** 47.1 MB (beats 35.57%)  
**Submitted:** 2026-12-09T05:11:13.014Z  

```java
class Solution {
    public int[] sortedSquares(int[] nums) {
      for(int i=0;i<nums.length;i++){
        nums[i]=nums[i]*nums[i];
      }
      
      int n=nums.length;
      for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            if(nums[i]<nums[j]){
                int temp=nums[j];
                nums[j]=nums[i];
                nums[i]=temp;
            }
        }
      }

      
      return nums;

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/squares-of-a-sorted-array/)