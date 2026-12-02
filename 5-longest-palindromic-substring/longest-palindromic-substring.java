class Solution {
    public String longestPalindrome(String s) 
    {
        String result="";

        for(int i=0;i<=s.length()-1;i++)
        {
            for(int j=i;j<=s.length()-1;j++)
            {
                String sub=s.substring(i,j+1);
                boolean isPallindrome=true;

                int left=0;
                int right=sub.length()-1;
                while(left<right)
                {
                    if(sub.charAt(left)!=sub.charAt(right))
                    {
                        isPallindrome=false;
                        break;
                    }
                    left++;
                    right--;
                }
                if(isPallindrome && sub.length()>result.length())
                {
                    result=sub;
                }
            }
           
        }
         return result;
    }
}