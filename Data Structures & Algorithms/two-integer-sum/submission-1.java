class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] a = new int[2];
        /*int i,j;
        for (i=0;i<nums.length;i++)
        {
            for(j=0;j<nums.length;j++)
            {
                if (nums[i]+nums[j] == target) {
                    a[0] = i;
                    a[1] = j;
                    return a;
                }
            }
        }*/
        Map<Integer,Integer> map = new HashMap<>();
        int i;
        for (i=0;i<nums.length;i++)
        {
            
            int n = target - nums[i];
            if (map.get(n) != null)
            {
                a[0] = map.get(n);
                a[1] = i;
                return a;
            }
            map.put(nums[i],i);
        }
        return a;
    }
}
