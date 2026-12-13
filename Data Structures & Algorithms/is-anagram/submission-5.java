class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
            return false;

        var sMap = new HashMap<Character, Integer>();
        var tMap = new HashMap<Character, Integer>();

        for (int i = 0; i < s.length(); i++) {
            var currentSCharCountPlusOne = sMap.getOrDefault(s.charAt(i), 0) + 1;
            sMap.put(s.charAt(i), currentSCharCountPlusOne);

            var currentTCharCountPlusOne = tMap.getOrDefault(t.charAt(i), 0) + 1;
            tMap.put(t.charAt(i), currentTCharCountPlusOne);
        }

        // for (int i = 0; i < s.length(); i++) {
        //     if ( !sMap.get(s.charAt(i)).equals(tMap.get(s.charAt(i))))
        //         return false;
        // }

        if (!sMap.equals(tMap))
            return false;

        return true;
    }
}
