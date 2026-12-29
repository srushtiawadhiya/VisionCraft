class Solution {
    public int minSubArrayLen(int target, int[] nums) {
       int sum = 0;
       int left  = 0 ;
       int min = Integer.MAX_VALUE;

       for(int right  = 0 ; right < nums.length ; right ++){
        sum += nums[right];
        while(sum >= target){
          int windowsize = right - left + 1;
          min = Math.min(min,windowsize);
          sum -= nums[left];
          left++;
        }
       }
       return min == Integer.MAX_VALUE ? 0 : min;
    }
}

