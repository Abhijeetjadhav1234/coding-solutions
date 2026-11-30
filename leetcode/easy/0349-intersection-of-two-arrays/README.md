# Intersection of Two Arrays

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two integer arrays `nums1` and `nums2`, return  *an array of their intersection*. Each element in the result must be  **unique**  and you may return the result in  **any order**.

 

Original
Java
 **Example 1:** 

```
Input: nums1 = [1,2,2,1], nums2 = [2,2]
Output: [2]

```

 **Example 2:** 

```
Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
Output: [9,4]
Explanation: [4,9] is also accepted.

```

 

 **Constraints:** 

- 1 <= nums1.length, nums2.length <= 1000
- 0 <= nums1[i], nums2[i] <= 1000

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 60.81%)  
**Memory:** 44.6 MB (beats 58.72%)  
**Submitted:** 2026-11-30T11:20:50.371Z  

```java
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer>map1=new HashMap<>();
        for(int i:nums1){
           map1.put(i, map1.getOrDefault(i,0)+1);
        }
        int j=0;
        int n=Math.min(nums1.length,nums2.length);
        int[] ans=new int[n];
        for(int i:nums2){
            if(map1.containsKey(i)){
               ans[j++]=i;
               
                map1.remove(i);
               
    

            }

        }
        return Arrays.copyOf(ans,j);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/intersection-of-two-arrays/)