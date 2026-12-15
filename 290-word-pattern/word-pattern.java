class Solution {
    public boolean wordPattern(String pattern, String s)
    {
        String words[]=s.split(" ");
        if(pattern.length()!=words.length)
        {
            return false;
        }
        for(int i=0;i<=pattern.length()-1;i++)
        {
            for(int j=0;j<=i-1;j++)
            {
                if(pattern.charAt(i)==pattern.charAt(j))
                {
                    if(!words[i].equals(words[j]))
                    {
                        return false;
                    }
                }
                if(pattern.charAt(i)!=pattern.charAt(j))
                {
                    if(words[i].equals(words[j]))
                    {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}