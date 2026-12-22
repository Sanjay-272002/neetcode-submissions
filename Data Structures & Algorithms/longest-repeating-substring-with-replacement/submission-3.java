class Solution {
    public int characterReplacement(String s, int k) {
        int start=0,end=0,res=0,max=0;
        HashMap<Character,Integer> store=new HashMap<>();

        while(end<s.length()){
          store.put(s.charAt(end),store.getOrDefault(s.charAt(end),0)+1);
          max=Math.max(max,store.get(s.charAt(end)));
          while((end-start+1)-max>k){
            store.put(s.charAt(start),store.get(s.charAt(start))-1);
            start++;
          }
        res=Math.max(res,end-start+1);
        end++;
        }
      return res;
    }
}
