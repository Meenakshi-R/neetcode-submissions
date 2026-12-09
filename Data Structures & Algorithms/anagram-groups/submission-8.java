class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagrams = new HashMap<>();

        for (String str : strs) {
            int[] freq = new int[26];

            for (char ch : str.toCharArray()) {
                freq[ch-'a']++;
            }
            String key = Arrays.toString(freq);
            anagrams.computeIfAbsent(key, x-> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(anagrams.values());
    }
}
