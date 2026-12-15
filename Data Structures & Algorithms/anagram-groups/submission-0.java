class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        var res = new HashMap<String, List<String>>();

        for (int i = 0; i < strs.length; i++) {
            var str = strs[i];
            var charArray = str.toCharArray();
            Arrays.sort(charArray);
            var sortedStr = new String(charArray);
            res.putIfAbsent(sortedStr, new ArrayList<>());
            res.get(sortedStr).add(str);
        }

        return new ArrayList<>(res.values());
    }
}
