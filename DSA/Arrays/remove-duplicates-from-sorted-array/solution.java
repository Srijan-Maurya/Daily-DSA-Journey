class Solution {
    public int removeDuplicates(int[] nums) {
        int count=1;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]==nums[i+1]){
                
            }else{
                nums[count]=nums[i+1];
                count++;
            }
        }
        return count;
        
    }
}