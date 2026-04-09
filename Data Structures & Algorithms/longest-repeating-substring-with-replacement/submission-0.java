class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> freq = new HashMap<>();

        int l = 0;
        int maxLen = 0;
        int maxCharFrequency = 0;

        for (int r = 0; r < s.length(); r++) {
            freq.put(s.charAt(r), freq.getOrDefault(s.charAt(r), 0) + 1);
            maxCharFrequency = Math.max(maxCharFrequency, freq.get(s.charAt(r)));

            while(r-l+1 - maxCharFrequency > k) {
                freq.put(s.charAt(l), freq.get(s.charAt(l)) - 1);
                l++;
            }

            maxLen = Math.max(maxLen, r-l+1);
        }

        return maxLen;   
    }
}
