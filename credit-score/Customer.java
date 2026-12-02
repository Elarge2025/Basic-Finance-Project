public class Customer {
    private int id;
    private int overdueDays;
    private int debtRatio;
    private int creditMonths;
    private int cardUsage;
    private int paidMonths; 

    public Customer(int id, int overdueDays, int debtRatio, int creditMonths, int cardUsage, int paidMonths) {
        this.id = id;
        this.overdueDays = overdueDays;
        this.debtRatio = debtRatio;
        this.creditMonths = creditMonths;
        this.cardUsage = cardUsage;
        this.paidMonths = paidMonths;
    }

        public int repaymentScore() {
        if (overdueDays >= 90) {
            return 0;
        } else if (overdueDays >= 30) {
            return 40;
        } else if (overdueDays >= 5) {
            return 70;
        } else {
            return 100;
        }
    }
}
