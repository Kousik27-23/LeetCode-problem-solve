class Solution {
    public int minimumRecolors(String blocks, int k) 
    {
        int whiteCount=0;
        for(int i=0;i<k;i++)
        {
            if(blocks.charAt(i)=='W')
            {
                whiteCount++;
            }
        }
        int minColors=whiteCount;
        for(int i=k;i<blocks.length();i++)
        {
            char oldChar=blocks.charAt(i-k);
            if(oldChar=='W')
            {
                whiteCount--;
            }
            char newChar=blocks.charAt(i);
            if(newChar=='W')
            {
                whiteCount++;
            }
            if(whiteCount<minColors)
            {
                minColors=whiteCount;
            }
        }
        return minColors;
    }
}