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

    public int debtScore() {
        if (debtRatio >= 300) {
            return 0;
        } else if (debtRatio >= 200){
            return 40;
        } else if (debtRatio >= 100){
            return 70;
        } else{
            return 100;
        }
    }

    public int periodScore() {
        if (creditMonths >= 60){
            return 100;
        } else if (creditMonths >= 24){
            return 70;
        } else if (creditMonths >= 12){
            return 40;
        } else{
            return 10;
        }
    }

    public int usageScore() {
        if (cardUsage >= 90){
            return 20;
        } else if (cardUsage >= 50){
            return 60;
        } else if (cardUsage >= 30){
            return 90;
        } else{
            return 100;
        }
    }

    public int paidScore() {
        if (paidMonths >= 24){
            return 100;
        } else if (paidMonths >= 12){
            return 70;
        } else if (paidMonths >= 1){
            return 40;
        } else{
            return 20;
        }
    }

    public int totalScore(){
        int sum = repaymentScore()*284
                + debtScore()*245
                + periodScore()*123
                + usageScore()*275
                + paidScore()*73;
        if (overdueDays >= 90){
            if (sum/100 >= 350){
                return 350;
            } else {
                return sum/100;
            }
        } else {
            return sum/100;
        }
    }

    public int getId() {
        return id;
    }

}
