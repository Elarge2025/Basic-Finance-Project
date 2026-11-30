public class Order {
    private int number;
    boolean isBuy;
    int stockPrice;
    int orderQuantity;

    public int getNumber(){
        return number;
    }

    public Order(int number, boolean isBuy, int stockPrice, int orderQuantity)
    {
        this.number = number;
        this.isBuy = isBuy;
        this.stockPrice = stockPrice;
        this.orderQuantity = orderQuantity;
    }
}
