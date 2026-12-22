import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        int distinct = 0;
        for (int f : freq) {
            if (f > 0) {
                distinct++;
            }
        }
        if (distinct <= k) return 0;
        Arrays.sort(freq);
        int ans = 0;
        int remove = distinct - k;
        for (int f : freq) {
            if (f > 0 && remove > 0) {
                ans += f;
                remove--;
            }
        }
        return ans;
    }
}