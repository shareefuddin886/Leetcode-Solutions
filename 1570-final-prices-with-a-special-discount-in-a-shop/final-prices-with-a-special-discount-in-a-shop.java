class Solution {
    public int[] finalPrices(int[] prices) {
        int len=prices.length;
        int[] arr=new int[len];
        int i=0;
        int j=i+1;
        for( i=0;i<len-1;i++){
            for( j=i+1;j<len;j++){
                arr[i] = prices[i];
                if(prices[j] <= prices[i]){
                    arr[i]=prices[i]-prices[j];
                    break;
                }
            }
            
        }
        arr[len-1]=prices[len-1];
        return arr;
    }
}

