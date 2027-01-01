class longestNonDecSubarr {
    public int longestSubarray(int[] nums) {
        
        int n=nums.length;
        int maxlen=1;
        int i=0;
        int prevLen=0;

        while(i<n){
            int j=i;

            while(j+1<n && nums[j]<=nums[j+1]){
                j++;
            }

            int len=j-i+1;

            maxlen=Math.max(maxlen,Math.min(len+1,n));
            //x is nums[i-1] 
            // nums[i-2] nums[i-1] nums[i]
            //replacing left of i

            if(i>=2){
                boolean leftval=nums[i-2]<=nums[i];

                //making edit at nums[i],i.e, x
                boolean currval=(i+1<n && nums[i-1]<=nums[i+1]);

                if(leftval || currval){
                    maxlen=Math.max(maxlen,prevLen+len);
                }
            }
            prevLen=len;
            i=j+1;
        }
        return maxlen;
    }
}