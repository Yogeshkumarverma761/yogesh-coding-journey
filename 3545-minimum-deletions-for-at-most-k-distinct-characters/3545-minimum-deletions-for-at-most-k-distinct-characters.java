class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (char ch : s.toCharArray()) freq[ch - 'a']++;

        PriorityQueue<Integer> keep = new PriorityQueue<>();
        for (int x : freq) {
            if (x == 0) continue;
            keep.offer(x);
            if (keep.size() > k) keep.poll();
        }

        int kept = 0;
        for (int x : keep) kept += x;

        return s.length() - kept;
    }
}