public class Main {
    public static void main(String[] args){
        Customer c1 = new Customer(1, 0, 300, 60, 90, 24);
        Customer c2 = new Customer(2, 0, 299, 59, 89, 23);
        Customer c3 = new Customer(3, 0, 100, 12, 30, 1);
        Customer c4 = new Customer(4, 0, 99, 11, 29, 0);
        Customer c5 = new Customer(5, 89, 0, 60, 0, 24);
        Customer c6 = new Customer(6, 90, 0, 60, 0, 24);

        System.out.println(c1.debtScore() + " " + c1.periodScore() + " " + c1.usageScore() + " " + c1.paidScore());
        System.out.println(c2.debtScore() + " " + c2.periodScore() + " " + c2.usageScore() + " " + c2.paidScore());
        System.out.println(c3.debtScore() + " " + c3.periodScore() + " " + c3.usageScore() + " " + c3.paidScore());
        System.out.println(c4.debtScore() + " " + c4.periodScore() + " " + c4.usageScore() + " " + c4.paidScore());
        System.out.println(c1.totalScore());
        System.out.println(c5.totalScore());
        System.out.println(c6.totalScore());
    }
    
}
