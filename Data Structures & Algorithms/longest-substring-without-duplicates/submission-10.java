class Solution {
    public int lengthOfLongestSubstring(String s) {
      int start=0,end=0,res=0;
      HashMap<Character,Integer> store=new HashMap<>();
      while(end<s.length()){
        if(store.containsKey(s.charAt(end))){
            start = Math.max(start, store.get(s.charAt(end)) + 1);
        }
        res=Math.max(res,end-start+1);
        store.put(s.charAt(end),end);
        end++;
      }

      return res;
    }
}
