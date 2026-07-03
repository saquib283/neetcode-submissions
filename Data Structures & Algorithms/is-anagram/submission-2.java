class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
        return false;
    }

        char[] sChar = s.toCharArray();
        char[] tChar = t.toCharArray();

        Arrays.sort(sChar);
        Arrays.sort(tChar);

        String sortedS = new String(sChar);
        String sortedT = new String(tChar);

        return sortedS.equals(sortedT);



    }
}
