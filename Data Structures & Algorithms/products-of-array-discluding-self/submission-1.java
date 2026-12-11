class Solution {
    public int[] productExceptSelf(int[] nums) {
        int i;
        int p = 1;
        int s = 1;
        int[] out = new int[nums.length];
        for(i=0;i<nums.length;i++)
        {
            out[i] = p;
            p = p*nums[i];
        }
        //System.out.println(Arrays.toString(out));
        for(i=nums.length-1;i>=0;i--)
        {
            out[i] *=  s;
          //  System.out.println(s);
            s*= nums[i];
            //System.out.println(s);
        }

        return out;
    }
}  
