class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int i;
        Map <Integer,Integer> map = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        for (i=0;i<nums.length;i++)
        {
           int key = nums[i];
           if (map.get(key) != null)
           {
            map.put(key, map.get(key)+1);
           }
           else
           {
            map.put(key,1);
           }
           
        }
        return map.entrySet().stream().sorted(Map.Entry.<Integer,Integer>comparingByValue().reversed()).limit(k).mapToInt(Map.Entry::getKey).toArray();
        //return list.stream().mapToInt(Integer::intValue).toArray();
    }
}
