class Solution {
    public boolean checkInclusion(String s1, String s2) {
        char[] s1Arr = s1.toCharArray();
        Arrays.sort(s1Arr);
        String sortedS1 = new String(s1Arr);
        int n=s1.length();

        for (int i = 0; i <= s2.length()-n; i++) {
            
                char[] subStrArr = s2.substring(i, i + n).toCharArray();
                Arrays.sort(subStrArr);
                String sortedSubStr = new String(subStrArr);

                if (sortedSubStr.equals(sortedS1)) {
                    return true;
                }
            
        }
        return false;
    }
}
