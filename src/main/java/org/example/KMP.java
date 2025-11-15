package org.example;

import java.util.ArrayList;
import java.util.List;

public class KMP {

    public String text;
    public String pattern;
    public int[] lps;
    public List<Integer> matches;
    public long preprocessingTime;
    public long searchTime;
    public int comparisons;

    public KMP(String text, String pattern) {
        this.text = text;
        this.pattern = pattern;
        this.matches = new ArrayList<>();
        this.comparisons = 0;
    }

    // Compute LPS array
    public void computeLPS() {
        int m = pattern.length();
        lps = new int[m];
        int len = 0;
        int i = 1;

        lps[0] = 0;

        while (i < m) {
            comparisons++;
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
    }

    // KMP search algorithm
    public List<Integer> search() {
        if (pattern.length() == 0 || text.length() == 0 || pattern.length() > text.length()) {
            return matches;
        }

        // Preprocessing
        long start = System.nanoTime();
        computeLPS();
        preprocessingTime = System.nanoTime() - start;

        // Search
        start = System.nanoTime();
        int n = text.length();
        int m = pattern.length();
        int i = 0; // text index
        int j = 0; // pattern index

        while (i < n) {
            comparisons++;
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }

            if (j == m) {
                matches.add(i - j);
                j = lps[j - 1];
            } else if (i < n && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        searchTime = System.nanoTime() - start;
        return matches;
    }
}