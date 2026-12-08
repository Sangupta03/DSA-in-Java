package Sliding_window;

class numOfSubArrThreshold {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n=arr.length;
        int left=0;
        int sum=0;
        int cnt=0;

        for(int right=0;right<n;right++){
            sum+=arr[right];

            while((right-left+1)>k){
                sum-=arr[left];
                left++;
            }

            if(right-left+1==k){
                int avg=sum/k;
                if(avg>=threshold){
                    cnt++; //increase and add 1 subarray to ans
                }
            }
        }
        return cnt;
    }
}