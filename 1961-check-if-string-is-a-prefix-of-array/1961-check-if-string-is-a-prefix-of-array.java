class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        for(int ind = 0 ; ind < words.length ; ind++){
           for(int p = 0; p < words[ind].length(); p++){
                    if(i == s.length() || s.charAt(i) != words[ind].charAt(p)) return false;
                i++;
           }
            if(i == s.length()) return true;
        }
        if(i == s.length()) return true;
        else return false;
    }
}