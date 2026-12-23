class Solution {
    public double findMaxAverage(int[] nums, int k)
    {
        //brute force
        // double max=Double.NEGATIVE_INFINITY;
        // for(int i=0;i<=nums.length-k;i++)
        // {
        //     int sum=0;
        //     for(int j=i;j<i+k;j++)
        //     {
        //         sum+=nums[j];
        //     }
        //     double avg=(double)sum/k;
        //     if(avg>max)

        //     {
        //         max=avg;
        //     }
        // }
        // return max;

        //optimize code using slideing window

        int sum=0;
        for(int i=0;i<k;i++)
        {
            sum+=nums[i];
        }
        int max=sum;
        for(int i=k;i<=nums.length-1;i++)
        {
            sum=sum-nums[i-k];
            sum=sum+nums[i];
            if(sum>max)
            {
                max=sum;
            }
        }
        

        return (double)max/k;
    }
}