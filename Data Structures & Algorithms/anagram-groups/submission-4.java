class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
    
   HashMap<String , List<String>> map = new HashMap<>();
  for(String s : strs){
    char [] cha = new char[26];
    for(char c : s.toCharArray() ){
        cha[ c -'a']++;
    }
    String key = Arrays.toString(cha);
    map.computeIfAbsent(key, x -> new ArrayList()).add(s);
  }
  return new ArrayList<>(map.values());
    }}