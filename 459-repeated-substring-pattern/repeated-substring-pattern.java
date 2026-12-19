class Solution {
    public boolean repeatedSubstringPattern(String s) 
    {
        //Brute-force approach
        // int n=s.length();
        // for(int i=1;i<=n/2;i++)
        // {
        //     if(n%i==0)
        //     {
        //         String sub=s.substring(0,i);
        //         String result="";
        //         for(int j=0;j<n/i;j++)
        //         {
        //             result+=sub;
        //         }
        //         if(result.equals(s))
        //         {
        //             return true;
        //         }
        //     }
        // }
        // return false;

        //optimize approach
        String str=s+s;
        String result=str.substring(1,str.length()-1);
        return result.contains(s);
    }
}