class Solution {
    public int calPoints(String[] opr) {
        Stack<String>  stk=new Stack<>();
        for(int i=0;i<opr.length;i++){
            if(opr[i].equals("C")){
                if(!stk.isEmpty()){
                    stk.pop();
                }
            }
            else if(opr[i].equals("D")){
                String ele=stk.pop();
                stk.push(ele);
                int val=Integer.parseInt(ele);
                val=val+val;
                String res=String.valueOf(val);

                stk.push(res);

            }
             else if(opr[i].equals("+")){
                String ele1=stk.pop();
                String ele2=stk.pop();
                stk.push(ele2);
                stk.push(ele1);
                int val1=Integer.parseInt(ele1);
                int val2=Integer.parseInt(ele2);
               int  val=val1+val2;
                String res=String.valueOf(val);

                stk.push(res);

            }
            else{
                stk.push(opr[i]);
            }

        }
      int sum=0;
        while(!stk.isEmpty()){
             sum=sum+Integer.parseInt(stk.pop());
        }
        return sum;
    }
}