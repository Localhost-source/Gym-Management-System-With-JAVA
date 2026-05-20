// RegularMember.java
public class RegularMember extends GymMember {
    private final int attendanceLimit = 30;
    private boolean   eligibleForUpgrade;
    private String    removalReason;
    private String    referralSource;
    private String    plan;
    private double    price;

    /** 
     * Original 9-arg constructor (still available if you ever need it) 
     */
    public RegularMember(int id,
                         String name,
                         String location,
                         String phone,
                         String email,
                         String gender,
                         String dob,
                         String membershipStartDate,
                         String referralSource) {
        initCommon(id, name, location, phone, email, gender, dob, membershipStartDate);
        this.referralSource     = referralSource;
        this.eligibleForUpgrade = false;
        this.removalReason      = "";
        this.plan               = "basic";
        this.price              = 6500.0;
    }

    /**
     * New 10-arg constructor so you can set an initial plan (basic/standard/deluxe)
     */
    public RegularMember(int id,
                         String name,
                         String location,
                         String phone,
                         String email,
                         String gender,
                         String dob,
                         String membershipStartDate,
                         String referralSource,
                         String initialPlan) {
        initCommon(id, name, location, phone, email, gender, dob, membershipStartDate);
        this.referralSource     = referralSource;
        this.eligibleForUpgrade = false;
        this.removalReason      = "";
        // apply the selected plan and its price
        this.plan  = initialPlan.toLowerCase();
        this.price = getPlanPrice(initialPlan);
    }

    // Accessors
    public int     getAttendanceLimit()   { return attendanceLimit; }
    public boolean isEligibleForUpgrade() { return eligibleForUpgrade; }
    public String  getRemovalReason()     { return removalReason; }
    public String  getReferralSource()    { return referralSource; }
    public String  getPlan()              { return plan; }
    public double  getPrice()             { return price; }

    @Override
    public void markAttendance() {
        attendance++;
        loyaltyPoints += 5;
        if (attendance >= attendanceLimit) {
            eligibleForUpgrade = true;
        }
    }

    public double getPlanPrice(String p) {
        switch (p.toLowerCase()) {
            case "basic":    return 6500;
            case "standard": return 12500;
            case "deluxe":   return 18500;
            default:         return -1;
        }
    }

    public String upgradePlan(String newPlan) {
        if (!eligibleForUpgrade) {
            return "Not eligible for upgrade (need " + attendanceLimit + " visits).";
        }
        if (newPlan.equalsIgnoreCase(plan)) {
            return "Already on plan: " + plan;
        }
        double np = getPlanPrice(newPlan);
        if (np < 0) {
            return "Invalid plan: " + newPlan;
        }
        plan  = newPlan.toLowerCase();
        price = np;
        return "Upgraded to " + plan + " plan. Price: " + price;
    }

    public void revertRegularMember(String reason) {
        resetMember();
        eligibleForUpgrade = false;
        plan               = "basic";
        price              = 6500;
        removalReason      = reason;
    }

    public void display() {
        displayCommon();
        System.out.println("Plan: " + plan);
        System.out.println("Price: " + price);
        if (!removalReason.isEmpty()) {
            System.out.println("Removal Reason: " + removalReason);
        }
    }
}
