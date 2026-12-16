class Solution {
    public int longestSubarray(int[] nums) {
        if(nums.length <= 2){
            return nums.length;
        }

        int[] left = new int[nums.length];
        int[] right = new int[nums.length];

        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        int maxLen = 1;

        for(int i=1; i<nums.length; i++){
            if(nums[i] >= nums[i-1]){
                left[i] = left[i-1]+1;
            }
            maxLen = Math.max(maxLen, left[i]);
        }

        for(int i=nums.length-2; i>=0; i--){
            if(nums[i] <= nums[i+1]){
                right[i] = right[i+1]+1;
            }
        }

        for(int i=0; i<nums.length; i++){
            if(i > 0){
                maxLen = Math.max(maxLen, left[i-1] + 1);
            }

            if(i < nums.length-1){
                maxLen = Math.max(maxLen, right[i+1] + 1);
            }

            if(i > 0 && i < nums.length-1 && nums[i-1] <= nums[i+1]){
                maxLen = Math.max(maxLen, left[i-1]+ 1 + right[i+1]);
            }
        }
        return maxLen;
    }
}
