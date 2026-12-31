class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) 
    {
        String [] temp=new String[list1.length];
        int min=Integer.MAX_VALUE;
        int count=0;
        for(int i=0;i<=list1.length-1;i++)
        {
            for(int j=0;j<=list2.length-1;j++)
            {
                if(list1[i].equals(list2[j]))
                {
                    int sum=i+j;
                    if(sum<min)
                    {
                        min=sum;
                         count=0;
                    temp[count]=list1[i];
                    count++;
                    }
                    else if(sum==min)
                     {
                    temp[count]=list1[i];
                    count++;
                    }
                   
                }
                
            }
        }
        String result []=new String[count];
        for(int i=0;i<count;i++)
        {
            result[i]=temp[i];
        }
        return result;
    }
}