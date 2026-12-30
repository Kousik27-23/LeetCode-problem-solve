class Solution {
    public String shortestCompletingWord(String licensePlate, String[] words)
    {
      int required []=new int[26];
      for(int i=0;i<licensePlate.length();i++)
      {
        char ch=Character.toLowerCase(licensePlate.charAt(i));
        if(ch>='a' && ch<='z')
        {
            required[ch -'a']++;
        }
      }
      String ans="";
      for(int i=0;i<=words.length-1;i++)
      {
        String word=words[i];
        int freq[]=new int[26];
        for(int j=0;j<word.length();j++)
        {
            char ch=word.charAt(j);
            freq[ch-'a']++;
        }
         boolean valid=true;
      for(int j=0;j<26;j++)
      {
        if(freq[j]<required[j])
        {
            valid=false;
            break;
        }
      }

      if(valid==true)
      {
        if(ans.equals("") || word.length()<ans.length())
        {
            ans=word;
        }
      }
      }

     
      return ans;
    }
}