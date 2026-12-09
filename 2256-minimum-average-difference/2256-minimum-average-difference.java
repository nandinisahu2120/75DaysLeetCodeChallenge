class Solution {
    public int minimumAverageDifference(int[] nums) {
        if(nums.length < 1) return 0;
        long[] prefix = new long[nums.length];
        long[] suffix = new long[nums.length];
        prefix[0] = nums[0];
        for(int i = 1 ; i < nums.length; i++){
            prefix[i] = prefix[i - 1] + nums[i];
        }
        suffix[nums.length - 1] = nums[nums.length - 1];
        for(int i = nums.length - 2 ; i >= 0 ; i--){
            suffix[i] = suffix[i + 1] + nums[i];
        }

        int min = (int ) 1e8, ind = -1;
        for(int i = 0 ; i < nums.length ; i++ ){
            int diff = (int)Math.abs(prefix[i] / (i + 1) - (i + 1 < nums.length ? suffix[i + 1] / (nums.length - i - 1): 0));
            if(diff < min){
                min = diff;
                ind = i;
            }
        }
        return ind;
    }
}