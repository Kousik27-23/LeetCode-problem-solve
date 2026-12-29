class Solution {
    public int maxVowels(String s, int k) 
    {
        int vowelCount=0;
        for(int i=0;i<k;i++)
        {
            char ch=s.charAt(i);
            if(ch=='a' || ch=='e'||ch=='i' || ch=='o'|| ch=='u')
            {
                vowelCount++;
            }
        }
        int maxVowel=vowelCount;

        for(int i=k;i<s.length();i++)
        {
            char oldChar=s.charAt(i-k);
             if(oldChar=='a' || oldChar=='e'||oldChar=='i' || oldChar=='o'|| oldChar=='u')
            {
                vowelCount--;
            }

            char newChar=s.charAt(i);
             if(newChar=='a' || newChar=='e'||newChar=='i' || newChar=='o'|| newChar=='u')
            {
                vowelCount++;
            }

            if(vowelCount>maxVowel)
            {
                maxVowel=vowelCount;
            }

        }
        return maxVowel;
    }
}