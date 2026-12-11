class Solution {
    public boolean isIsomorphic(String s, String t) 
    {
        // if(s.length()!=t.length())
        // {
        //     return false;
        // }
        // for(int i=0;i<=s.length()-1;i++)
        // {
           
        //    for(int j=0;j<=i-1;j++)
        //    {
        //     if(s.charAt(i)==s.charAt(j))
        //     {
        //        if(t.charAt(i)!=t.charAt(j))
        //        {
        //         return false;
        //        }
        //     }

        //     if(t.charAt(i)==t.charAt(j))
        //     {
        //         if(s.charAt(i)!=s.charAt(j))
        //         {
        //             return false;
        //         }
        //     }

        //    }
        // }
        // return true;


        int arr1[]=new int[256];
        int arr2[]=new int[256];

        for(int i=0;i<=s.length()-1;i++)
        {
            char ch1=s.charAt(i);
            char ch2=t.charAt(i);
            if(arr1[ch1]!=arr2[ch2])
            {
                return false;
            }
            arr1[ch1]=i+1;
            arr2[ch2]=i+1;
        }
        return true;
    }
}