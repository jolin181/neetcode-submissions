class Solution {
    public int lengthOfLongestSubstring(String s) {
      HashMap<Character,Integer> map=new HashMap<>();
      int n=s.length();
      int i=0;
      int j=0;
      int max=0;

      while(j<n){
         char ch=s.charAt(j);
         map.put(ch,map.getOrDefault(ch,0)+1);

         while(map.get(ch)>1){
            char last=s.charAt(i);
            map.put(last,map.get(last)-1);
            i++;
         }
         max=Math.max(max,j-i+1);
         j++;
      }   
      return max;
    }
}
