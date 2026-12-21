class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq = new int[26];
        for(char ch : word.toCharArray()){
            freq[ch - 'a']++;
        }
        // boolean[] vis = new boolean[26];
        int ans = 0;
        for(int i = 0 ; i < chars.length() ; i++){
            char ch = chars.charAt(i);
            ans += Math.min(freq[ch - 'a'], limits[i]);
        }
        return ans;
    }
}