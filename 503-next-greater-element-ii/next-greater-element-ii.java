class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> stk=new Stack<>();
       
        int n=nums.length;
         int[] res=new int[n];
        for(int i=n-1;i>=0;i--){
            stk.push(nums[i]);
        }
        for(int i=n-1;i>=0;i--){
            while(!stk.isEmpty() && stk.peek()<=nums[i]){
                stk.pop();
            }
            if(stk.isEmpty()){
                stk.push(nums[i]);
                res[i]=-1;
            }
            else{
                res[i]=stk.peek();
                stk.push(nums[i]);
            }
        }
        return res;
    }
}