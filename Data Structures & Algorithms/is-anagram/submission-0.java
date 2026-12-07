class Solution {
    public boolean isAnagram(String s, String t) {
        int n=s.length();
        int m=t.length();

        if(n!=m)return false;
        int[]fre=new int[26];
        for(char ch:s.toCharArray()){
            fre[ch-'a']++;
        }
        for(char ch:t.toCharArray()){
            fre[ch-'a']--;
            if(fre[ch-'a']<0){
                return false;
            }
        }
        return true;
    }
}
