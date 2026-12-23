class Solution {
    public int leftSide(int[] nums, int target, int n){
        int l = 0;
        int r = n-1;

        int result = -1;

        while(l <= r){

            int mid = l + (r - l)/2;

            if(nums[mid] == target){
                result = mid;
                r = mid - 1;
            }
            else if(nums[mid] > target){
                r = mid - 1;
            }
            else{
                l = mid + 1;
            }

        }

        return result;

    }

    public int rightSide(int[] nums, int target, int n){
        int l = 0;
        int r = n-1;

        int result = -1;

        while(l <= r){

            int mid = l + (r - l)/2;

            if(nums[mid] == target){
                result = mid;
                l = mid + 1;
            }
            else if(nums[mid] > target){
                r = mid - 1;
            }
            else{
                l = mid + 1;
            }

        }

        return result;

    }


    public int[] searchRange(int[] nums, int target) {
        int n = nums.length;

        int first = leftSide(nums, target, n);
        int last = rightSide(nums, target, n);

        return new int[]{first, last};
    }
}