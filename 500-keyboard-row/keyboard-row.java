class Solution {
    public String[] findWords(String[] words) 
    {
       String row1="qwertyuiop";
       String row2="asdfghjkl";
       String row3="zxcvbnm";

        String result []=new String[words.length];
        
        int count=0;
        for(int i=0;i<=words.length-1;i++)
        {
            String word=words[i].toLowerCase();
            char ch=word.charAt(0);

            String row="";
            if(row1.contains(String.valueOf(ch)))
            {
                row=row1;
            }
            else if(row2.contains(String.valueOf(ch)))
            {
                row=row2;
            }
            else
            {
                row=row3;
            }

            boolean found=true;
            for(int j=1;j<=word.length()-1;j++)
            {
                if(!row.contains(String.valueOf(word.charAt(j))))
                {
                    found=false;
                    break;
                }
            }
            if(found)
            {
                result[count]=words[i];
                count++;
            }

        }

        return java.util.Arrays.copyOf(result,count);
        
    }
}