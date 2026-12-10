class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer , Integer> hp = new HashMap<>();
        int n = nums.length;
        for(int i = 0 ; i < n ; i++){
            hp.put(nums[i] ,i);
        }
        for(int[] it : operations){
            int ind = hp.get(it[0]);
            hp.remove(it[0]);
            hp.put(it[1], ind);
        }
        int[] ans = new int[nums.length];
        for(Map.Entry<Integer, Integer> entry : hp.entrySet()){
            int ind = entry.getValue();
            int val = entry.getKey();
            ans[ind] = val;
        }
        return ans;
    }
}