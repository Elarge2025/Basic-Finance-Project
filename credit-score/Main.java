public class Main {
    public static void main(String[] args){
        Customer c1 = new Customer(1, 4, 0, 0, 0, 0);
        Customer c2 = new Customer(2, 5, 0, 0, 0, 0);
        Customer c3 = new Customer(3, 89, 0, 0, 0, 0);
        Customer c4 = new Customer(4, 90, 0, 0, 0, 0);

        System.out.println(c1.repaymentScore());
        System.out.println(c2.repaymentScore());
        System.out.println(c3.repaymentScore());
        System.out.println(c4.repaymentScore());
    }
    
}
