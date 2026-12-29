class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> stk=new Stack<>();
        stk.push(s.charAt(0));
        int n=s.length()-1;
       for(int i=1;i<=n;i++){
        char ele=s.charAt(i);
        if(stk.size()>0 && ele==stk.peek()){
            stk.pop();
        }
        else{
            stk.push(ele);
        }
       }
       StringBuilder result=new StringBuilder();
       while(!stk.isEmpty()){
           result.append(stk.pop());
       }
       return result.reverse().toString();

    }
}