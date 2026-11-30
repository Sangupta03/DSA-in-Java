class Cashier {

    private int discount;
    private int cnt;
    private int n;
    private int[] priceMap;
    
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.cnt=0;
        this.n=n;
        this.discount=discount;

        this.priceMap=new int[201];

        for(int i=0;i<products.length;i++){
            priceMap[products[i]]=prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {

        cnt++;
        double bill=0.0;

        for(int i=0;i<product.length;i++){
            bill+=priceMap[product[i]]*amount[i];
        }

        if(cnt%n==0){
            bill=bill*((100-discount)/100.0);
        }

        return bill;
    }
}