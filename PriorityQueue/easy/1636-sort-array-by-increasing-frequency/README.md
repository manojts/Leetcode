# Sort Array by Increasing Frequency

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array of integers `nums`, sort the array in **increasing** order based on the frequency of the values. If multiple values have the same frequency, sort them in **decreasing** order.

Return the *sorted array*.

 

Original
Java
**Example 1:**

```
Input: nums = [1,1,2,2,2,3]
Output: [3,1,1,2,2,2]
Explanation: '3' has a frequency of 1, '1' has a frequency of 2, and '2' has a frequency of 3.

```

**Example 2:**

```
Input: nums = [2,3,1,3,2]
Output: [1,3,3,2,2]
Explanation: '2' and '3' both have a frequency of 2, so they are sorted in decreasing order.

```

**Example 3:**

```
Input: nums = [-1,1,-6,4,5,-6,1,4,1]
Output: [5,-1,4,4,-6,-6,1,1,1]
```

 

**Constraints:**

- 1 <= nums.length <= 100
- -100 <= nums[i] <= 100

## Solution

**Language:** Java  
**Runtime:** 9 ms (beats 49.58%)  
**Memory:** 45.2 MB (beats 31.08%)  
**Submitted:** 2026-12-18T00:55:19.529Z  

```java
class Solution {
    public int[] frequencySort(int[] nums) {
        Map<Integer, Integer> map = new HashMap<Integer, Integer>();
        int index = 0;
        int[] result = new int[nums.length];
        Integer[] array = new Integer[nums.length];
        for(int i:nums){
            map.put(i, map.getOrDefault(i, 0)+1);
            array[index] = i;
            index++;
        }
        Arrays.sort(array, (a,b)->
        {
            if(map.get(a).equals(map.get(b))) return b - a;
            return map.get(a) - map.get(b);
        });
        index = 0;
        for(Integer i: array){
            result[index] = i;
            index++;
        }
        return result;

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/sort-array-by-increasing-frequency/)