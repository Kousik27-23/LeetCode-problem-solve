class Solution {
    public int maximumProduct(int[] nums) 
    {
        int largest = Integer.MIN_VALUE;
        int sLargest = Integer.MIN_VALUE;
        int tLargest = Integer.MIN_VALUE;

        int smallest = Integer.MAX_VALUE;
        int sSmallest = Integer.MAX_VALUE;

        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] > largest)
            {
                tLargest = sLargest;
                sLargest = largest;
                largest = nums[i];
            }
            else if(nums[i] > sLargest)
            {
                tLargest = sLargest;
                sLargest = nums[i];
            }
            else if(nums[i] > tLargest)
            {
                tLargest = nums[i];
            }

            if(nums[i] < smallest)
            {
                sSmallest = smallest;
                smallest = nums[i];
            }
            else if(nums[i] < sSmallest)
            {
                sSmallest = nums[i];
            }
        }

        int product1 = largest * sLargest * tLargest;
        int product2 = largest * smallest * sSmallest;

        return Math.max(product1, product2);
    }
}