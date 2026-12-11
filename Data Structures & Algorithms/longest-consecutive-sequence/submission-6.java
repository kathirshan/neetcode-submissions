class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));
        int  fs,i;
        int fc = 1;
        int count = 1;
        int start = 0;
        if (nums.length == 0)
        {
            return 0;
        }
        for(i=0;i<nums.length-1;i++)
        {
            if (nums[i] == nums[i+1]-1)
            {
                if (count == 1)
                {
                start = i;
                }
                count++;
                if (i == nums.length-2) 
                {
                    if (count > fc)
                    {
                    fc = count;
                }
                }
            }
            else if (nums[i] == nums[i+1])
            {
                if (i == nums.length-2) 
                {
                    if (count > fc)
                    {
                    fc = count;
                    }
                }
                continue;
            }
            else
            {
                if (count > fc)
                {
                    fc = count;
                    fs = start;
                }
                count = 1;
            }
        }
        return fc;
    }
}
