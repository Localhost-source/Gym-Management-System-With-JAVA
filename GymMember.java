// GymMember.java
public abstract class GymMember {
    // common fields
    protected int id;
    protected String name;
    protected String location;
    protected String phone;
    protected String email;
    protected String gender;
    protected String dob;
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;

    public GymMember() { }

    /**
     * Must be called by every subclass ctor to initialize all common fields.
     */
    public void initCommon(int id,
                           String name,
                           String location,
                           String phone,
                           String email,
                           String gender,
                           String dob,
                           String membershipStartDate) {
        this.id                  = id;
        this.name                = name;
        this.location            = location;
        this.phone               = phone;
        this.email               = email;
        this.gender              = gender;
        this.dob                 = dob;
        this.membershipStartDate = membershipStartDate;
        this.attendance          = 0;
        this.loyaltyPoints       = 0.0;
        this.activeStatus        = false;
    }

    // Accessors
    public int    getId()                  { return id; }
    public String getName()                { return name; }
    public String getLocation()            { return location; }
    public String getPhone()               { return phone; }
    public String getEmail()               { return email; }
    public String getGender()              { return gender; }
    public String getDob()                 { return dob; }
    public String getMembershipStartDate() { return membershipStartDate; }
    public int    getAttendance()          { return attendance; }
    public double getLoyaltyPoints()       { return loyaltyPoints; }
    public boolean isActive()              { return activeStatus; }

    // Subclasses implement their own attendance policy
    public abstract void markAttendance();

    public void activateMembership()   { activeStatus = true; }
    public void deactivateMembership() { if (activeStatus) activeStatus = false; }

    public void resetMember() {
        activeStatus  = false;
        attendance    = 0;
        loyaltyPoints = 0.0;
    }

    /** Display all common fields */
    public void displayCommon() {
        System.out.println("ID: "                  + id);
        System.out.println("Name: "                + name);
        System.out.println("Location: "            + location);
        System.out.println("Phone: "               + phone);
        System.out.println("Email: "               + email);
        System.out.println("Gender: "              + gender);
        System.out.println("DOB: "                 + dob);
        System.out.println("Membership Start: "    + membershipStartDate);
        System.out.println("Attendance: "          + attendance);
        System.out.println("Loyalty Points: "      + loyaltyPoints);
        System.out.println("Active Status: "       + activeStatus);
    }
}
