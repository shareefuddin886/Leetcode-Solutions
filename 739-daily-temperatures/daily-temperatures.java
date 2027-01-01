class Solution {
    public int[] dailyTemperatures(int[] temp) {
        Stack<Integer> stk=new Stack<>();
        Stack<Integer> stkidx=new Stack<>();
        int[] res=new int[temp.length];
        int n=temp.length;

         res[n-1]=0;
         stk.push(temp[n-1]);
         stkidx.push(n-1);
        for(int i=n-2;i>=0;i--){
           if(temp[i]<stk.peek()){
            res[i]=stkidx.peek()-i;
            stk.push(temp[i]);
            stkidx.push(i);
           }
           else{
            while(!stk.isEmpty() &&  temp[i]>=stk.peek()){
                stk.pop();
                stkidx.pop();
            }
            if(stk.isEmpty()){
                stk.push(temp[i]);
                stkidx.push(i);
            }
            else {
            res[i]=stkidx.peek()-i;
            stk.push(temp[i]);
            stkidx.push(i);
           }
        }
        

    }return res;
}
}