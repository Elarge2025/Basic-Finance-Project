public class Order {
    private int number;
    private boolean isBuy;
    private int stockPrice;
    private int orderQuantity;

    public int getNumber(){
        return number;
    }

    public boolean isBuy() { // 뒤에 ()로 isBuy와 isBuy()를 구분할 수 있음
        return isBuy;
    }

    public int getStockPrice(){
        return stockPrice;
    }

    public int getOrderQuantity(){
        return orderQuantity;
    }

    public void reduce(int a){ // void 이므로 돌려주는 값이 없다.
        if (a <= orderQuantity){
            orderQuantity -= a;
        }
        else{
            throw new IllegalArgumentException("남은 수량보다 많이 줄일 수 없음");
        }
    }

    public Order(int number, boolean isBuy, int stockPrice, int orderQuantity)
    {
        this.number = number;
        this.isBuy = isBuy;
        this.stockPrice = stockPrice;
        this.orderQuantity = orderQuantity;
    }
}
