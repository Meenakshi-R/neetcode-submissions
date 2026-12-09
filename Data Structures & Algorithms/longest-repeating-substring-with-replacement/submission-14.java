class Solution {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        Map<Character, Integer> count = new HashMap<>();
        int maxFreq = 0;
        int left = 0, right = 0, length = 0;

        while (right < n) {
            char ch = s.charAt(right);
            count.merge(ch, 1, Integer::sum);
            maxFreq = Math.max(maxFreq, count.get(ch));

            if ((right-left+1)-maxFreq > k) {
                char leftChar = s.charAt(left);
                left++;
                count.merge(leftChar, -1, Integer::sum);
            }
            length = Math.max(length, right-left+1);
            right++;
        }
        return length;
    }
}
