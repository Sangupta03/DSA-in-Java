
class minAvgDiff {
    public int minimumAverageDifference(int[] nums) {
        
        int n=nums.length;
        if(n==1) return 0;
        
        long total=0;

        for(int num:nums){
            total+=num;
        }

        long runSum=0;

        long ans=Long.MAX_VALUE;
        int idx=-1;

        for(int i=0;i<n;i++){
            runSum+=nums[i];
            long front=runSum/(i+1);
            long back=(i==n-1)?0:(total-runSum)/(n-i-1);

            long diff=Math.abs(front-back);

            if(diff<ans){
                ans=diff;
                idx=i;
            }
        }
        return idx;
    }
}