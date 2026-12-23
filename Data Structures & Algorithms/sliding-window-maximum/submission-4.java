class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
       PriorityQueue<int[] > pq=new PriorityQueue<>((a,b)->b[0]-a[0]);
       int[] output = new int[nums.length - k + 1];
       int ind=0;
       for(int i=0;i<nums.length;i++){
        pq.offer(new int[]{nums[i],i});
        if(i+1>=k){
            while(pq.peek()[1]<=i-k) pq.poll();
            output[ind++]=pq.peek()[0];
        }
       }
     return output;
    }
}
