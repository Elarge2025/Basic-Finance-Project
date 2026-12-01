import java.util.PriorityQueue;

public class Engine {
    private PriorityQueue<Order> sellPq = new PriorityQueue<>(
            (a,b) -> {
                if (a.getStockPrice() != b.getStockPrice()){
                    return Integer.compare(a.getStockPrice(), b.getStockPrice());
                }
                return Integer.compare(a.getNumber(), b.getNumber());
            }
        );
    private PriorityQueue<Order> buyPq = new PriorityQueue<>(
            (a,b) -> {
                if (a.getStockPrice() != b.getStockPrice()){
                    return Integer.compare(-a.getStockPrice(), -b.getStockPrice());
                }
                return Integer.compare(a.getNumber(), b.getNumber());
            }
        );    // PQTest에서 복사

    public void submit(Order order) {
        if (order.isBuy()){
            while (order.getOrderQuantity() > 0) {
                Order best = sellPq.peek();
                if (best == null || order.getStockPrice() < best.getStockPrice()){
                    break;
                }
                int a = Math.min(order.getOrderQuantity(), best.getOrderQuantity());
                System.out.println(order.getNumber()+"번 매수 주문 체결 완료: "+best.getNumber()+"번, "+best.getStockPrice()+"원, "+a+"주");
                best.reduce(a);
                order.reduce(a);
                if (best.getOrderQuantity() == 0){
                    sellPq.poll();
                }
            }   
            if (order.getOrderQuantity() > 0){
                buyPq.add(order);
            }
        }
        else {
            while (order.getOrderQuantity() > 0) {
                Order best = buyPq.peek();
                if (best == null || order.getStockPrice() > best.getStockPrice()){
                    break;
                }
                int a = Math.min(order.getOrderQuantity(), best.getOrderQuantity());
                System.out.println(order.getNumber()+"번 매도 주문 체결 완료: "+best.getNumber()+"번, "+best.getStockPrice()+"원, "+a+"주");
                best.reduce(a);
                order.reduce(a);
                if (best.getOrderQuantity() == 0){
                    buyPq.poll();
                }
            }   
            if (order.getOrderQuantity() > 0){
                sellPq.add(order);
            }
        }
    }

    public void printRemaining(){
        System.out.println("남은 매수:");
        while (buyPq.peek() != null) {
            Order o = buyPq.poll();
            System.out.println("(" + o.getNumber() + ", " + o.getStockPrice() + ", " + o.getOrderQuantity() + ")");
        }
        System.out.println("남은 매도:");
        while (sellPq.peek() != null) {
            Order o = sellPq.poll();
            System.out.println("(" + o.getNumber() + ", " + o.getStockPrice() + ", " + o.getOrderQuantity() + ")");
        }
    }
}