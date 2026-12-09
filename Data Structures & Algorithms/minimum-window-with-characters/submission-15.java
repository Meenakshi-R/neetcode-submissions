class Solution {
    public String minWindow(String s, String t) {
        int n = s.length(), counter = t.length();
        int left = 0, right = 0;
        if (n < counter) {
            return "";
        }
        Map<Character, Integer> count = new HashMap<>();
        for (char ch : s.toCharArray()) {
            count.put(ch, 0);
        }
        for (char ch : t.toCharArray()) {
            count.merge(ch, 1, Integer::sum);
        }
        int length = Integer.MAX_VALUE, startIndex = 0;

        while (right < n) {
            char ch = s.charAt(right);
            if (count.get(ch) > 0) {
                counter--;
            }
            count.merge(ch, -1, Integer::sum);
            right++;
            
            while (counter == 0) {
                if (length > (right-left)) {
                    length = right-left;
                    startIndex = left;
                }
                char leftChar = s.charAt(left);
                count.merge(leftChar, 1, Integer::sum);
                if (count.get(leftChar) > 0) {
                    counter++;
                }
                left++;
            }
        }
        return length == Integer.MAX_VALUE ? "" : s.substring(startIndex, startIndex+length);
    }
}
