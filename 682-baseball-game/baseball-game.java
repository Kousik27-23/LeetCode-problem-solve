class Solution {
    public int calPoints(String[] operations) 
    {
        int arr[]=new int[operations.length];
        int count=0;
        for(int i=0;i<=operations.length-1;i++)
        {
            if(operations[i].equals("C"))
            {
                count--;
            }
            else if(operations[i].equals("D"))
            {
                arr[count]=arr[count-1]*2;
                count++;
            }
            else if(operations[i].equals("+"))
            {
                arr[count]=arr[count-1]+arr[count-2];
                count++;
            }
            else
            {
                arr[count] = Integer.parseInt(operations[i]);
                count++;
            }
        }
        int sum=0;
        for(int i=0;i<=count-1;i++)
        {
            sum+=arr[i];
        }
        return sum;
    }
}