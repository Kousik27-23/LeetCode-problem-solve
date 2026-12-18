class Solution {
    public char findTheDifference(String s, String t) 
    {
       int arr[]=new int[26];
       for(int i=0;i<=s.length()-1;i++)
       {
        char ch=s.charAt(i);
        arr[ch-'a']++;
       }
       for(int i=0;i<=t.length()-1;i++)
       {
        char ch=t.charAt(i);
            if(arr[ch -'a']==0)
            {
                return ch;
            }
            arr[ch-'a']--;
           
       }
       return ' ';
    }
}