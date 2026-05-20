// PremiumMember.java
public class PremiumMember extends GymMember {
    private final double premiumCharge = 50000.0;
    private String        personalTrainer;
    private boolean       fullPayment;
    private double        paidAmount;
    private double        discountAmount;

    public PremiumMember(int id,
                         String name,
                         String location,
                         String phone,
                         String email,
                         String gender,
                         String dob,
                         String membershipStartDate,
                         String personalTrainer) {
        initCommon(id, name, location, phone, email, gender, dob, membershipStartDate);
        this.personalTrainer = personalTrainer;
        this.fullPayment     = false;
        this.paidAmount      = 0.0;
        this.discountAmount  = 0.0;
    }

    // Accessors
    public double  getPremiumCharge()   { return premiumCharge; }
    public String  getPersonalTrainer() { return personalTrainer; }
    public boolean isFullPayment()      { return fullPayment; }
    public double  getPaidAmount()      { return paidAmount; }
    public double  getDiscountAmount()  { return discountAmount; }

    @Override
    public void markAttendance() {
        attendance++;
        loyaltyPoints += 10;
    }

    public String payDueAmount(double amount) {
        if (fullPayment) {
            return "Payment already completed.";
        }
        if (amount <= 0) {
            return "Paid amount must be positive.";
        }
        paidAmount += amount;
        if (paidAmount > premiumCharge) {
            paidAmount -= amount;
            return "Overpayment not allowed.";
        }
        double remaining = premiumCharge - paidAmount;
        if (remaining == 0) {
            fullPayment = true;
            return "Paid in full. No remaining balance.";
        }
        return "Paid " + amount + ". Remaining: " + remaining;
    }

    public String calculateDiscount() {
        if (!fullPayment) {
            return "No discount until full payment.";
        }
        discountAmount = premiumCharge * 0.10;
        return "Discount applied: " + discountAmount;
    }

    public void revertPremiumMember() {
        resetMember();
        personalTrainer = "";
        fullPayment     = false;
        paidAmount      = 0.0;
        discountAmount  = 0.0;
    }

    public void display() {
        displayCommon();
        System.out.println("Personal Trainer: " + personalTrainer);
        System.out.println("Paid Amount: "      + paidAmount);
        System.out.println("Full Payment: "     + fullPayment);
        double remaining = premiumCharge - paidAmount;
        if (!fullPayment) {
            System.out.println("Remaining Amount: " + remaining);
        } else {
            System.out.println("Discount Amount: "  + discountAmount);
        }
    }
}
