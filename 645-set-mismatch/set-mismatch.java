class Solution {
    public int[] findErrorNums(int[] nums) 
    {

        //brute force approach
        // int duplicate=-1;
        // int missing=-1;
        // for(int i=0;i<=nums.length-1;i++)
        // {
        //     for(int j=i+1;j<=nums.length-1;j++)
        //     {
        //         if(nums[i]==nums[j])
        //         {
        //             duplicate=nums[i];
        //             break;
        //         }
        //     }
        // }

        // for(int i=1;i<=nums.length;i++)
        // {
        //     boolean foundMissing=false;
        //     for(int j=0;j<=nums.length-1;j++)
        //     {
        //       if(i==nums[j])
        //       {
        //           foundMissing=true;
        //         break;
        //       }
        //     }
        //     if(foundMissing==false)
        //     {
        //         missing=i;
        //     }
        // }
        // return  new int[]{duplicate,missing};


        //optimize in frequency array
        int duplicate =-1;
        int missing=-1;
        int n=nums.length;
        int count[]=new int[n+1];
        for(int i=0;i<=n-1;i++)
        {
            count[nums[i]]++;
        }
        for(int i=1;i<=n;i++)
        {
            if(count[i]==2)
            {
                duplicate=i;
            }
            else if(count[i]==0)
            {
                missing=i;
            }
        }
        return new int[]{duplicate,missing};
    }
}