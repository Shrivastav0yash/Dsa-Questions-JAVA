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
        int lower = 0;
        int upper = n;

        while(lower <= upper){
            
            int middle = lower + (upper-lower)/2;
            int index = lowerBoundBinarySearch(nums, middle);
            int count = n - index;
            if(count == middle) return middle;
            else if(count > middle) lower = middle + 1;
            else upper = middle - 1;
        }

        return -1;
    }
}