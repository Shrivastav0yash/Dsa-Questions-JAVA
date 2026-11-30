class Solution {

    public int lowerBoundBinarySearch(int[] nums, int x){
        int r = nums.length - 1;
        int l =0;
        int ans = r+1; // default answer
        while(l <= r){
            int mid = l + (r-l) / 2;

            if( x <= nums[mid]){
                ans = mid;
                r = mid-1;
            }
            else{
                l = mid+1;
            }
        }

        return ans;
    }

    public int specialArray(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;

        for(int x = 0; x<= n; x++){
            int index = lowerBoundBinarySearch(nums, x);
            int count = n - index;
            if(count == x) return x;
        }

        return -1;
    }
}