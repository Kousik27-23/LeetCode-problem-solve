class Solution {
    public int findLHS(int[] nums) 
    {
        int max=0;
        for(int i=0;i<=nums.length-1;i++)
        {
            int count1=0;
            int count2=0;
            for(int j=0;j<=nums.length-1;j++)
            {
                if(nums[i]==nums[j])
                {
                    count1++;
                }
                if(nums[i]+1==nums[j])
                {
                    count2++;
                }
            }
            if(count1 > 0 && count2 >0)
            {
                int total=count1+count2;
                if(total>max)
                {
                    max=total;
                }
            }
        }
        return max;
    }
}