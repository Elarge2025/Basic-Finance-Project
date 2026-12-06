import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        Customer c1 = new Customer(1, 0, 300, 60, 90, 24);
        Customer c2 = new Customer(2, 0, 299, 59, 89, 23);
        Customer c3 = new Customer(3, 0, 100, 12, 30, 1);
        Customer c4 = new Customer(4, 0, 99, 11, 29, 0);
        Customer c5 = new Customer(5, 89, 0, 60, 0, 24);
        Customer c6 = new Customer(6, 90, 0, 60, 0, 24);
        Customer c7 = new Customer(7, 0, 100, 12, 30, 1);

        System.out.println(c1.totalScore());
        System.out.println(c2.totalScore());
        System.out.println(c3.totalScore());
        System.out.println(c4.totalScore());
        System.out.println(c5.totalScore());
        System.out.println(c6.totalScore());
        System.out.println(c7.totalScore());

        ArrayList<Customer> cs = new ArrayList<>();
        cs.add(c1);
        cs.add(c2);
        cs.add(c3);
        cs.add(c4);
        cs.add(c5);
        cs.add(c6);
        cs.add(c7);

        cs.sort((a,b) -> {
           if (a.totalScore() != b.totalScore()){
               return Integer.compare(-a.totalScore(), -b.totalScore());
           }
           return Integer.compare(a.getId(), b.getId());
        });

        for (Customer c : cs){
            System.out.println(c.getId() + ": "+ c.totalScore());
        }
    }
}
