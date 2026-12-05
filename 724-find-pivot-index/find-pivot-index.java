class Solution {
    public int pivotIndex(int[] nums) {
        int sum = 0;
        for(int num : nums) sum += num;
        int lsum = 0;
        for(int i = 0 ; i < nums.length ; i++){
            int rsum = sum - lsum - nums[i];
            if(rsum - lsum == 0) return i;
            lsum += nums[i];
        }
        return -1;
    }
}