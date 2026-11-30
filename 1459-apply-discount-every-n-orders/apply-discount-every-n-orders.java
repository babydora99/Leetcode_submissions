//HashMap + Class Design
class Cashier {
    HashMap<Integer,Integer> priceMap;
    int n;
    int discount;
    int customerCount;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        this.customerCount=0;
        priceMap=new HashMap<>();

        //store prod ID and Its price
        for(int i=0;i<products.length;i++){
            priceMap.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill=0;

        //calculate subtotal
        for(int i=0;i<product.length;i++){
            int id=product[i];
            int quantity=amount[i];

            bill+=priceMap.get(id)*quantity;
        }
        //count this customer
        customerCount++;

        //Appy discount to every nth customer
        if(customerCount%n==0){
            bill=bill*(100-discount)/100.0;
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */