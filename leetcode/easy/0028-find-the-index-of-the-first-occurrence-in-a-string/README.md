# Find the Index of the First Occurrence in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `needle` and `haystack`, return the index of the first occurrence of `needle` in `haystack`, or `-1` if `needle` is not part of `haystack`.

 

Original
Java
 **Example 1:** 

```
Input: haystack = "sadbutsad", needle = "sad"
Output: 0
Explanation: "sad" occurs at index 0 and 6.
The first occurrence is at index 0, so we return 0.

```

 **Example 2:** 

```
Input: haystack = "leetcode", needle = "leeto"
Output: -1
Explanation: "leeto" did not occur in "leetcode", so we return -1.

```

 

 **Constraints:** 

- `1 <= haystack.length, needle.length <= 104`
- `haystack` and `needle` consist of only lowercase English characters.

## Solution

**Language:** Java  
**Runtime:** 195 ms (beats 5.15%)  
**Memory:** 42.5 MB (beats 67.03%)  
**Submitted:** 2026-12-30T09:53:01.065Z  

```java
class Solution {
    public int strStr(String haystack, String needle) {
        int ans=0;
        int i=0;
        while(i<haystack.length()){
            ans=i;
            int j=0;
            int s=i;
            while(j<needle.length() && s<haystack.length()){
                char ch1=haystack.charAt(s);
                char ch2=needle.charAt(j);
                if(ch1!=ch2){
                    break;
                }
                j++;
                s++;

            }
            if(j==needle.length()){
                return ans;
            }
            i++;
        }
        return -1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/)