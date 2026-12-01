import java.util.PriorityQueue;

public class PQTest {
    public static void main(String[] args){
        PriorityQueue<Order> sellPq = new PriorityQueue<>(
            (a,b) -> {
                if (a.getStockPrice() != b.getStockPrice()){
                    return Integer.compare(a.getStockPrice(), b.getStockPrice());
                }
                return Integer.compare(a.getNumber(), b.getNumber());
            }
        );

        PriorityQueue<Order> buyPq = new PriorityQueue<>(
            (a,b) -> {
                if (a.getStockPrice() != b.getStockPrice()){
                    return Integer.compare(-a.getStockPrice(), -b.getStockPrice());
                }
                return Integer.compare(a.getNumber(), b.getNumber());
            }
        );

        sellPq.add(new Order(1, false, 100, 10));
        sellPq.add(new Order(2, false, 98, 5));
        sellPq.add(new Order(3, false, 98, 5));
        sellPq.add(new Order(4, false, 98, 5));

        buyPq.add(new Order(5, true, 97, 10));
        buyPq.add(new Order(6, true, 99, 10));
        buyPq.add(new Order(7, true, 99, 10));
        buyPq.add(new Order(8, true, 90, 10));
        
        while (!sellPq.isEmpty()){
            Order top = sellPq.poll();
            System.out.println(top.getNumber());
        }

        while (!buyPq.isEmpty()){
            Order top = buyPq.poll();
            System.out.println(top.getNumber());
        }
    }
}