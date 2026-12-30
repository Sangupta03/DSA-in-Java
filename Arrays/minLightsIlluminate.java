class minLightsIlluminate {
    public int minLights(int[] lights) {
        int cnt=0;
        int n=lights.length;

        int[] diff=new int[n];

        for(int i=0;i<n;i++){
            int v=lights[i];
            if(lights[i]>0){
                int L=Math.max(0,i-v);
                int R=Math.min(n-1,i+v);

                diff[L]+=1;
                if(R+1<n){
                    diff[R+1]-=1;
                }
            }
        }

        int preSum=0;  //cumulative sum

        for(int i=0;i<n;i++){
            preSum+=diff[i];

            if(preSum==0){ //no light
                preSum+=1;
                cnt++; //1 bulb needed
                //1 bulb at i+1 is put
                int R=Math.min(n-1,i+2); //light can reach there

                if(R+1<n){
                    diff[R+1]-=1;
                }
            }
        }
        return cnt;
    }
}