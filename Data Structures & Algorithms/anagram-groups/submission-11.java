class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        boolean[] strVisited = new boolean[strs.length];

        for (int i = 0; i < strs.length; i++) {
            if (strVisited[i]) continue;

            List<String> anagram = new ArrayList<>();
            anagram.add(strs[i]);
            strVisited[i] = true;

            for (int j = i + 1; j < strs.length; j++) {
                if (!strVisited[j] && isAnagram(strs[i], strs[j])) {
                    anagram.add(strs[j]);
                    strVisited[j] = true;
                }
            }

            result.add(anagram);
        }

        return result;
    }

    static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }

        for (int n : freq) {
            if (n != 0) return false;
        }
        return true;
    }
}
