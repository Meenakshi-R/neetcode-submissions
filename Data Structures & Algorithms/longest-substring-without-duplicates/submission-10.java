class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int left = 0, right = 0, length = 0;
        Set<Character> set = new HashSet<>();

        while (right < n) {
            char ch = s.charAt(right);

            while (set.contains(ch)) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(ch);
            length = Math.max(length, right-left+1);
            right++;
        }
        return length;
    }
}