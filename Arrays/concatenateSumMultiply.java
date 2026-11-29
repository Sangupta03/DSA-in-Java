class concatenataSumMultiply {
    public long sumAndMultiply(int num) {
        long ans=0;
        long sum=0;
        long place=1;

        while(num>0){
            int d=num%10;
            num=num/10;
            if(d==0) continue;
            
            ans=ans+d*place;
            place*=10;
            sum=sum+d;
            
        }

        return ans*sum;
    }
}