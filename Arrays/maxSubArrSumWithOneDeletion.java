class maxSubarrSumOneDeletion {
    public int maximumSum(int[] arr) {
        int noDelete = arr[0];  
        int oneDelete = 0;      
        int ans = arr[0];

        for (int i = 1; i < arr.length; i++) {

            oneDelete = Math.max(oneDelete + arr[i], noDelete);
            noDelete = Math.max(arr[i], noDelete + arr[i]);
            ans = Math.max(ans, Math.max(noDelete, oneDelete));
        }

        return ans;
    }
}