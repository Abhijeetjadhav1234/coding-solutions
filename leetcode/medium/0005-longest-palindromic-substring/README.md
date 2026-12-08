# Longest Palindromic Substring

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s`, return  *the longest*   *palindromic*   *substring*  in `s`.

 

Original
Java
 **Example 1:** 

```
Input: s = "babad"
Output: "bab"
Explanation: "aba" is also a valid answer.

```

 **Example 2:** 

```
Input: s = "cbbd"
Output: "bb"

```

 

 **Constraints:** 

- 1 <= s.length <= 1000
- s consist of only digits and English letters.

## Solution

**Language:** Java  
**Runtime:** 1918 ms (beats 5.47%)  
**Memory:** 43.1 MB (beats 71.16%)  
**Submitted:** 2026-12-08T09:43:53.366Z  

```java
class Solution {
    public boolean palindromw(String s,int i,int j){
        while(i<j){
            if(s.charAt(i)!=s.charAt(j))
            return false;
            i++;
            j--;
        }
        return true;
    }
    public String longestPalindrome(String s) {
        int maxx=0;
        int mi=0;
        int mj=0;
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                 if(palindromw(s,i,j)){
                    if(maxx<j-i+1){
                        mi=i;
                        mj=j+1;
                        maxx=j-i+1;
                    }
                 }
            }
        }
        return s.substring(mi,mj);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-palindromic-substring/)