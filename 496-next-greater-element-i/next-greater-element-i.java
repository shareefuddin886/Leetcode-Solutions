class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] arr=new int[nums1.length];
        for(int i=0;i<nums1.length;i++){
            int idx=0;
            for(int j=0;j<nums2.length;j++){
             if(nums2[j]==nums1[i]){
                idx=j;
                break;
             }
            }
            for(int k=idx;k<nums2.length;k++){
                if(nums2[k]>nums1[i]){
                arr[i]=nums2[k];
                break;
                }
            }
            if(arr[i]==0){
                arr[i]=-1;
            }
        }
        return arr;
    }
}