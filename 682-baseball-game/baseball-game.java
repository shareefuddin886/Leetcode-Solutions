class Solution {
    public int calPoints(String[] opr) {
        Stack<Integer>  stk=new Stack<>();
        for(int i=0;i<opr.length;i++){
            if(opr[i].equals("C")){
                if(!stk.isEmpty()){
                    stk.pop();
                }
            }
            else if(opr[i].equals("D")){
                int ele=stk.peek();

                stk.push(2*ele);

            }
             else if(opr[i].equals("+")){
                int first=stk.pop();
                int second=stk.pop();
                stk.push(second);
                stk.push(first);
                stk.push(first+second);
                

                


            }
            else{
                stk.push(Integer.parseInt(opr[i]));
            }

        }
      int sum=0;
        while(!stk.isEmpty()){
             sum=sum+stk.pop();
        }
        return sum;
    }
}