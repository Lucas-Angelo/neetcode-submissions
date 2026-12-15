class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        var res = new HashMap<String, List<String>>();

        /*
            - Time complexity: O(m∗nlogn) 
            - Space complexity: O(m∗n)
        Where m is the number of strings and n is the length of the longest string
        */

        // for (int i = 0; i < strs.length; i++) {
        //     var str = strs[i];
        //     var charArray = str.toCharArray();
        //     Arrays.sort(charArray);
        //     var sortedStr = new String(charArray);
        //     res.putIfAbsent(sortedStr, new ArrayList<>());
        //     res.get(sortedStr).add(str);
        // }       

        /*
            - Time complexity: O(m∗n) 
            - Space complexity: O(m) auxiliary space and O(m∗n) total space
        Where m is the number of strings and n is the length of the longest string
        */

        for (int i = 0; i < strs.length; i++) {
            var str = strs[i].toLowerCase();
            
            int[] count = new int[26]; // considering: English letters
            var strCharArray = str.toCharArray();
            for (int j = 0; j < strCharArray.length; j++) {
                var singleChar = strCharArray[j];
                count[singleChar - 'a']++;
            }
            
            String key = Arrays.toString(count);
            res.putIfAbsent(key, new ArrayList<>());
            res.get(key).add(str);
        }

        return new ArrayList<>(res.values());
    }
}
