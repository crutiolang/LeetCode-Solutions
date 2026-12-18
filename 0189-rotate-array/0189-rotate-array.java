class Solution {
    public void rotate(int[] nums, int k) {
        int j=0;
       int[] temp = new int[nums.length];
       k=k%nums.length;
       for(int i=nums.length-k;i<nums.length;i++){
        temp[j]=nums[i];
        j++;
       }
       for(int i=0;i<nums.length-k;i++){
        temp[j]=nums[i];
        j++;
       }
       for(int r=0;r<temp.length;r++){
        nums[r]=temp[r];
       }
    }
}