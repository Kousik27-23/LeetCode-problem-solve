class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        int result[] = new int[nums1.length];

        for(int i = 0; i <=nums1.length-1; i++) {

            boolean found = false;
            // result[i] = -1;
            int max=-1;
            for(int j = 0; j < nums2.length; j++)
            {

                if(nums1[i] == nums2[j] || found==true)
                {
                   found=true;
                   if(nums1[i]<nums2[j])
                   {
                    max=nums2[j];
                    break;
                   }
                }
            }
            result[i]=max;
        }

        return result;
    }
}