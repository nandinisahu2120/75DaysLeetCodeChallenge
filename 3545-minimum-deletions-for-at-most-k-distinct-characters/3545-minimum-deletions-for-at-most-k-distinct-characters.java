class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        Set<Character> st = new HashSet<>();
        for(char ch : s.toCharArray()){
            freq[ch - 'a']++;
            st.add(ch);
        }
        int i = -1, ans = 0 ;
        k = st.size() - k;
        Arrays.sort(freq);
        while(k > 0 && i < 25){
            i++;
            if(freq[i] == 0) continue;
            k--;
            ans += freq[i];
            // i++;
        }
        return ans;
    }
}