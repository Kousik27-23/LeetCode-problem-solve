class Solution {
    public int countSegments(String s) 
    {
        // String arr[]=s.split(" ");
        // int count=0;
        // for(int i=0;i<=arr.length-1;i++)
        // {
        //     count++;
        // }
        // return count;

        int count=0;
        for(int i=0;i<=s.length()-1;i++)
        {
            if(s.charAt(i)!=' ' && (i==0 || s.charAt(i-1)==' '))
            {
                count++;
            }
        }
        return count;

    }
}