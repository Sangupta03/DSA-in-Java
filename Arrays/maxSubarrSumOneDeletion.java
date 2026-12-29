class maxSubarrSumOneDeletion {
    public int maximumSum(int[] arr) {
        int noDelete = arr[0];
        int oneDelete = 0;
        int ans = arr[0];

        for (int i = 1; i < arr.length; i++) {
            int x = arr[i];
            oneDelete = Math.max(noDelete, oneDelete + x);
            noDelete = Math.max(x, noDelete + x);
            ans = Math.max(ans, Math.max(noDelete, oneDelete));
        }

        return ans;
    }
}

