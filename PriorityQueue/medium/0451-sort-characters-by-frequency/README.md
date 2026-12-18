# Sort Characters By Frequency

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s`, sort it in **decreasing order** based on the **frequency** of the characters. The **frequency** of a character is the number of times it appears in the string.

Return *the sorted string*. If there are multiple answers, return *any of them*.

 

Original
Java
**Example 1:**

```
Input: s = "tree"
Output: "eert"
Explanation: 'e' appears twice while 'r' and 't' both appear once.
So 'e' must appear before both 'r' and 't'. Therefore "eetr" is also a valid answer.

```

**Example 2:**

```
Input: s = "cccaaa"
Output: "aaaccc"
Explanation: Both 'c' and 'a' appear three times, so both "cccaaa" and "aaaccc" are valid answers.
Note that "cacaca" is incorrect, as the same characters must be together.

```

**Example 3:**

```
Input: s = "Aabb"
Output: "bbAa"
Explanation: "bbaA" is also a valid answer, but "Aabb" is incorrect.
Note that 'A' and 'a' are treated as two different characters.

```

 

**Constraints:**

- 1 <= s.length <= 5 * 105
- s consists of uppercase and lowercase English letters and digits.

## Solution

**Language:** Java  
**Runtime:** 59 ms (beats 8.55%)  
**Memory:** 47.5 MB (beats 7.72%)  
**Submitted:** 2026-12-18T00:25:05.589Z  

```java
class Solution {
    public String frequencySort(String s) {
         Character[] array = new Character[s.length()];

        for (int i = 0; i < s.length(); i++) {
            array[i] = s.charAt(i);
        }
        HashMap<Character, Integer> map3 = new HashMap<>();
        for (Character c : array) {
            map3.put(c, map3.getOrDefault(c, 0) + 1);
        }
        Arrays.sort(array, (a, b) -> {
            if(map3.get(b).equals(map3.get(a))){
                return Character.compare(a, b);
            }
            return map3.get(b) - map3.get(a);
            
            }
        );
        StringBuilder sb = new StringBuilder(array.length);
        for (Character c : array) {
            sb.append(c);
        }
        return sb.toString();

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/sort-characters-by-frequency/)