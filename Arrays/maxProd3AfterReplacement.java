class maxProd3AfterReplacement {
    public long maxProduct(int[] nums) {
        
        long s_max=0;
        long max=0;

        for(int x:nums){
            long abs=Math.abs(x);
            if(abs>=max){
                s_max=max;
                max=abs;
            }
            else if(abs>s_max){
                s_max=abs;
            }
        }

        
        return max*s_max*100000L;
    }
}