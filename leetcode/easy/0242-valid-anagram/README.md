# Valid Anagram

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "anagram", t = "nagaram"

 **Output:**  true

 **Example 2:** 

 **Input:**  s = "rat", t = "car"

 **Output:**  false

 

 **Constraints:** 

- 1 <= s.length, t.length <= 5 * 104
- s and t consist of lowercase English letters.

 

 **Follow up:**  What if the inputs contain Unicode characters? How would you adapt your solution to such a case?

## Solution

**Language:** Java  
**Runtime:** 7 ms (beats 35.36%)  
**Memory:** 45.9 MB (beats 42.51%)  
**Submitted:** 2026-12-04T10:53:26.731Z  

```java
class Solution {
    public boolean isAnagram(String s, String t) {
       if(s.length()!=t.length()){
        return false;
       }
       char[] s1=s.toCharArray();
       char[] t1=t.toCharArray();
       Arrays.sort(s1);
       Arrays.sort(t1);
       String s2=new String(s1);
       String t2=new String(t1);
       for(int i=0;i<s2.length();i++){
        if(s2.charAt(i)!=t2.charAt(i)){
            return false;
        }
       }
       return true;
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-anagram/)