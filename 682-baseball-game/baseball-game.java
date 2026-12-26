class Solution {
    public int calPoints(String[] operations) 
    {

        //1-using arry

        // int arr[]=new int[operations.length];
        // int count=0;
        // for(int i=0;i<=operations.length-1;i++)
        // {
        //     if(operations[i].equals("C"))
        //     {
        //         count--;
        //     }
        //     else if(operations[i].equals("D"))
        //     {
        //         arr[count]=arr[count-1]*2;
        //         count++;
        //     }
        //     else if(operations[i].equals("+"))
        //     {
        //         arr[count]=arr[count-1]+arr[count-2];
        //         count++;
        //     }
        //     else
        //     {
        //         arr[count] = Integer.parseInt(operations[i]);
        //         count++;
        //     }
        // }
        // int sum=0;
        // for(int i=0;i<=count-1;i++)
        // {
        //     sum+=arr[i];
        // }
        // return sum;


        //2-Using stack

        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<=operations.length-1;i++)
        {
            if(operations[i].equals("C"))
            {
                stack.pop();
            }
            else if(operations[i].equals("D"))
            {
                int value=stack.peek()*2;
                stack.push(value);
            }
            else if(operations[i].equals("+"))
            {
                int first=stack.pop();
                int second=stack.peek();
                stack.push(first);
                stack.push(first+second);
            }
            else
            {
                stack.push(Integer.parseInt(operations[i]));
            }
        }

        int sum=0;
        for(int i=0;i<=stack.size()-1;i++)
        {
            sum+=stack.get(i);
        }
        return sum;
    }
}