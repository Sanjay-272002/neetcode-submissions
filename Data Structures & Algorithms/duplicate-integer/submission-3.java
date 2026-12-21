class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> store=new HashSet<>();

        for(int num : nums){
            if(store.contains(num)) return true;
            store.add(num);
        }

        return false;
    }
}