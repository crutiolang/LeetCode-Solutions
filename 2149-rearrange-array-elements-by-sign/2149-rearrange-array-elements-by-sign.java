class Solution {
    public int[] rearrangeArray(int[] nums){
        int j=0;
        List<Integer> lesser = new ArrayList<>();
        List<Integer> more= new ArrayList<>();
        int[] combine = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]>0){
                more.add(nums[i]);
            }
            else{
                lesser.add(nums[i]);
            }
        }
        for(int i=0;i<nums.length;i++){
            if(i%2==0){
                combine[i] = more.get(j);
            }
            else{
                combine[i] = lesser.get(j);
                j++;
            }
        }
        return combine;


    }
}