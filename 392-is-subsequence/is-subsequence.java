class Solution {
    public boolean isSubsequence(String s, String t) 
    {
        char[] arr1=s.toCharArray();
        char[] arr2=t.toCharArray();

        int j=0;
        for(int i=0;i<=arr2.length-1;i++)
        {
            if(j<arr1.length && (arr1[j]==arr2[i]))
            {
                j++;
            }
        }
        return j==arr1.length;
    }
}