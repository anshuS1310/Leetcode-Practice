class Cashier {
    private int n,discount;
    private Map<Integer,Integer> p;
    private int c=0; 
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        this.p=new HashMap<>(products.length * 2);
        for(int i=0;i<products.length;i++){
            this.p.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        c++; 
        double total=0;
        for(int i=0;i<product.length;i++){
            total+=this.p.get(product[i])*amount[i];
        }
        if(c%n==0){
            return total*((100 - discount)/100.00);
        }
        return total;
    }
}