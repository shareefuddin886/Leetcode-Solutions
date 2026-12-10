class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0; i<nums.length;i++){
          map.put(nums[i], i);


        }
        int key=0;
        int value=0;
        for(int i=0;i<operations.length;i++){
            for(int j=0;j<operations[0].length;j++){
                if(j<1){
                    key=operations[i][j];
                }
                else value=operations[i][j]; 
            }
        if(map.containsKey(key)){
            int index=map.get(key);
            nums[index]=value;
            map.put(value,index);
    
        }
        }

  return nums;
    }
}