class Solution {
    public boolean isAnagram(String s, String t) {
       if(s.length()!=t.length()) return false;

       int [] store= new int[26];

       for(int i=0;i<s.length();i++){
        int sind=s.charAt(i)-'a';
        int tind=t.charAt(i)-'a';
        store[sind]++;
        store[tind]--;
       }
       for(int i=0;i<26;i++){
        if(store[i]!=0) return false;
       }

       return true;
    }
}
