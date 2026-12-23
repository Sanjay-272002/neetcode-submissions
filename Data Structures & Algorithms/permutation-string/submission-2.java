class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;
        int [] freq1=new int[26];
        int [] freq2=new int[26];
        int match=0;

        for(int i=0;i<s1.length();i++){
            freq1[s1.charAt(i)-'a']++;
            freq2[s2.charAt(i)-'a']++;
        }

        for(int i=0;i<26;i++){
            if(freq1[i]==freq2[i]) match++;
        }

        int st=0,index=0;
        for(int i=s1.length();i<s2.length();i++){
            if(match==26) return true;
            index=s2.charAt(i)-'a';
            freq2[index]++;
            if(freq1[index]==freq2[index])match++;
            if(freq1[index]+1==freq2[index]) match--;

            index=s2.charAt(st++)-'a';
            freq2[index]--;
            if(freq1[index]==freq2[index])match++;
            if(freq1[index]-1==freq2[index])match--;
        }
        return match==26;
    }
}
