class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();

        for(String str: strs){
            int[] alph = new int[26];
            char[] charArr =  str.toCharArray();

            for(char c: charArr){
                alph[c-'a']++;
            }

            String key = Arrays.toString(alph);

            map.computeIfAbsent(key, k->new ArrayList<>()).add(str);
        }
        List<List<String>> result = new ArrayList<>();

        for(List<String> anangrams : map.values()){
            result.add(anangrams);
        }  

        return result;


    }
}
