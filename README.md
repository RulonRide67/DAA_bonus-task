# KMP String Matching Algorithm - Analysis Report

## 1. Introduction

This report analyzes the implementation of the Knuth-Morris-Pratt (KMP) algorithm for string pattern matching. Three test cases were run to check performance and validate the algorithm's O(n+m) complexity.

---

## 2. Test Results

### Test Cases Overview

| Test Name | Text Length | Pattern | Pattern Length | Matches Found |
|-----------|-------------|---------|----------------|---------------|
| Short String | 10 | "ABABA" | 5 | 1 |
| Medium String | 143 | "fox" | 3 | 4 |
| Long String | 894 | "algorithm" | 9 | 12 |

### Performance Results

| Test Name | Total Time (ms) | Comparisons | Comparisons/Character |
|-----------|----------------|-------------|----------------------|
| Short String | 0.0077 | 15 | 1.50 |
| Medium String | 0.0127 | 145 | 1.01 |
| Long String | 0.0730 | 902 | 1.01 |

**Key Points:**
- All tests completed in under 1 millisecond
- Larger texts show better efficiency (closer to 1:1 comparison ratio)
- Preprocessing time is minimal (< 0.01 ms in all cases)

---

## 3. Complexity Analysis

### Time Complexity

**Expected:** O(n + m) where n = text length, m = pattern length

**Actual Results:**
- Short: 15 comparisons for 10 characters = 1.50 ratio
- Medium: 145 comparisons for 143 characters = 1.01 ratio  
- Long: 902 comparisons for 894 characters = 1.01 ratio

The results confirm linear time complexity. The short string has a higher ratio because the pattern is half the text length, but medium and long strings show nearly perfect 1:1 ratio.

### Space Complexity

**Expected:** O(m) for LPS array

| Pattern | Length | LPS Array |
|---------|--------|-----------|
| "ABABA" | 5 | [0,0,1,2,3] |
| "fox" | 3 | [0,0,0] |
| "algorithm" | 9 | [0,0,0,0,0,0,0,0,0] |

Space usage matches pattern length as expected.

---

## 4. Performance Analysis

### Execution Time Breakdown

For the Long String test:
- Preprocessing: 0.0008 ms (1.1%)
- Search: 0.0722 ms (98.9%)

Preprocessing overhead is negligible, especially for longer texts.

### Scalability

The algorithm scales linearly:
- 10 chars → 0.0077 ms
- 143 chars → 0.0127 ms (14x size, 1.6x time)
- 894 chars → 0.0730 ms (89x size, 9.5x time)

**Projected performance for larger inputs:**
- 10,000 chars: ~0.8 ms
- 100,000 chars: ~8 ms
- 1,000,000 chars: ~80 ms

---

## 5. Pattern Analysis

### LPS Array Explanation

The LPS (Longest Proper Prefix which is also Suffix) array helps skip unnecessary comparisons:

- **"ABABA"** has LPS [0,0,1,2,3] - the pattern repeats itself, so mismatches can skip back efficiently
- **"fox"** and **"algorithm"** have all zeros - no repeating parts, but algorithm still works efficiently

### Match Distribution

| Test | Total Matches | Match Density | 
|------|--------------|---------------|
| Short | 1 | 10% |
| Medium | 4 | 2.8% |
| Long | 12 | 1.3% |

Performance stays consistent regardless of how many matches are found.

---

## 6. KMP vs Naive Algorithm

| Metric | Naive | KMP | Difference |
|--------|-------|-----|------------|
| Time Complexity | O(n × m) | O(n + m) | Much better |
| Backtracking | Yes | No | KMP advantage |
| Long String Comparisons | ~8,000 | 902 | 89% fewer |

**Main Advantage:** KMP never re-checks characters it already matched. The naive algorithm might check the same characters multiple times.

---

## 7. Conclusions

### What We Found

1. **Linear complexity confirmed** - comparisons grow at same rate as text length
2. **Very fast** - all tests under 1ms, even the 894 character text
3. **Efficient** - only ~1 comparison per character for medium/long texts
4. **Small overhead** - preprocessing takes less than 2% of total time
5. **Consistent** - works well with any pattern type

### Pros and Cons

**Advantages:**
- Predictable linear performance
- No backtracking needed
- Works on any text/pattern
- Very low memory usage

**Limitations:**
- Tiny overhead for very short texts (< 20 chars)
- Only searches for one pattern at a time
- Naive algorithm might be faster for 1-2 character patterns

### When to Use KMP

Good for:
- Texts longer than 100 characters
- When you need consistent performance
- Real-time search applications
- Any standard text search

Not necessary for:
- Very short texts (< 20 chars)
- Single character searches
- When searching for multiple patterns (use Aho-Corasick instead)

---

## 8. Final Recommendations

1. **Ready for use** - algorithm performs as expected
2. **Best for medium/long texts** - most efficient over 100 characters
3. **Can be optimized** - save LPS arrays if searching same pattern multiple times
4. **Consider alternatives** for special cases:
   - Multiple patterns: Aho-Corasick
   - Very long patterns: Boyer-Moore
