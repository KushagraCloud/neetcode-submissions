class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map=new HashMap<>();
        for (int i=0; i<strs.length; i++){
            char[] chars = strs[i].toCharArray();
            Arrays.sort(chars);
            String ss=new String(chars);
            if (!map.containsKey(ss)){
                map.put(ss, new ArrayList<>());
            }
            map.get(ss).add(strs[i]);
        }
        return new ArrayList<>(map.values());
    }
}
