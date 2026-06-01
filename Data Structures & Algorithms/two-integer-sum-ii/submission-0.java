class Solution {
    public int[] twoSum(int[] numbers, int target) {
   HashMap<Integer, Integer> map = new HashMap<>();
   for(int i=0 ; i<numbers.length; i++){
   int common = target - numbers[i];
   if(map.containsKey(common)){
    return new int [] {map.get(common) , i+1};
   }
   map.put(numbers[i] , i+1);
    }
    return new int[0];
     }
}
