class Solution {
    public boolean canConstruct(String ransomNote, String magazine) 
    {

        //Brute-force approach
        // StringBuilder sb=new StringBuilder(magazine);

        // for(int i=0;i<=ransomNote.length()-1;i++)
        // {
        //     char ch=ransomNote.charAt(i);

        //     int index=sb.indexOf(String.valueOf(ch));

        //     if(index==-1)
        //     {
        //         return false;
        //     }
        //     sb.deleteCharAt(index);
        // }
        // return true;

        //optimize code

        int arr[]=new int[26];

        for(int i=0;i<=magazine.length()-1;i++)
        {
            char ch=magazine.charAt(i);
            arr[ch -'a']++;
        }
        for(int i=0;i<=ransomNote.length()-1;i++)
        {
            char ch=ransomNote.charAt(i);
            if(arr[ch - 'a']==0)
            {
                return false;
            }
            arr[ch - 'a']--;
        }
        return true;
    }
}