class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> dq=new LinkedList<>();
        int [] output=new int[nums.length-k+1];
        int st=0,end=0;
        while(end<nums.length){
            while(!dq.isEmpty() && nums[dq.getLast()]<nums[end]) dq.removeLast();
            dq.addLast(end);
            if(st>dq.getFirst()) dq.removeFirst();;
            if(end+1>=k){
                output[st]=nums[dq.getFirst()];
                st++;
            }
            end++;
        }

        return output;
    }
}
