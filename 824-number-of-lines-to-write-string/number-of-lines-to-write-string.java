class Solution {
    public int[] numberOfLines(int[] widths, String s) 
    {
        int lines=1;
        int sum=0;
        // for(int i=0;i<=s.length()-1;i++)
        // {
        //     char ch=s.charAt(i);
        //     int width=widths[ch - 'a'];
        //     if(sum+width > 100)
        //     {
        //         lines++;
        //         sum=width;
        //     }
        //     else
        //     {
        //         sum=sum+width;
        //     }
        // }

        for(char ch:s.toCharArray())
        {
            int width=widths[ch - 'a'];
            if(sum+width > 100)
            {
                lines++;
                sum=0;
            }
            sum+=width;
        }
        return new int[]{lines,sum};
    }
}