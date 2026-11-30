class Solution {
    public int find(int[] nums, int x){
        int count = 0;
        for(int i=0; i<nums.length; i++){
            if(x <= nums[i]){
                count++;
            }
        }

        return count;
    }

    public int specialArray(int[] nums) {
        int n = nums.length;

        for(int x = 0; x<=n ; x++){
            int count = find(nums, x);
            if(count == x){
                return x;
            }
        }

        return -1;
    }
}