public class Main {
    public static void main(String[] args){
        Engine engine = new Engine();
        engine.submit(new Order(1, false, 98, 4));
        engine.submit(new Order(2, false, 98, 5));
        engine.submit(new Order(3, false, 100, 10));
        engine.submit(new Order(4, true, 99, 12));
        engine.printRemaining();

        Engine engine2 = new Engine();
        engine2.submit(new Order(1, false, 100, 10));
        engine2.submit(new Order(2, false, 98, 10));
        engine2.submit(new Order(3, false, 98, 10));
        engine2.submit(new Order(4, true, 99, 10));
        engine2.submit(new Order(5, true, 97, 10));
        engine2.submit(new Order(6, true, 101, 10));
        engine2.submit(new Order(7, true, 90, 10));
        engine2.submit(new Order(8, false, 96, 10));
        engine2.printRemaining();
    }    
}