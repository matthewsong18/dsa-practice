class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        HashMap<Character, Integer> firstCharCount = new HashMap();
        HashMap<Character, Integer> secondCharCount = new HashMap();

        for (int i = 0; i < s.length(); i++) {
            if (firstCharCount.containsKey(s.charAt(i))) {
                int currentCount = firstCharCount.get(s.charAt(i));
                firstCharCount.put(s.charAt(i), ++currentCount);
            } else {
                firstCharCount.put(s.charAt(i), 1);
            }
            
            if (secondCharCount.containsKey(t.charAt(i))) {
                int currentCount = secondCharCount.get(t.charAt(i));
                secondCharCount.put(t.charAt(i), ++currentCount);
            } else {
                secondCharCount.put(t.charAt(i), 1);
            }
        }

        if (firstCharCount.equals(secondCharCount)) {
            return true;
        }
        return false;
    }
}
