class Solution {
    public int[] finalPrices(int[] prices) {
        int[] arr=new int[prices.length];
        Stack<Integer> stk=new Stack<>();
        int n=prices.length;
        stk.push(prices[n-1]);
        arr[n-1]=prices[n-1];

        for(int i=n-2;i>=0;i--){
           if(prices[i]>=stk.peek()){
            arr[i]=prices[i]-stk.peek();

            stk.push(prices[i]);
           }
          else if( !stk.isEmpty() && prices[i]<stk.peek()){
            while(!stk.isEmpty() && prices[i]<stk.peek()){
              stk.pop();
            }
            if(!stk.isEmpty() && prices[i]>=stk.peek()){
            arr[i]=prices[i]-stk.peek();

            stk.push(prices[i]);
            
          }
          else{
            stk.push(prices[i]);
            arr[i]=prices[i];
          }
        }
       
    } 
    return arr;
}
}