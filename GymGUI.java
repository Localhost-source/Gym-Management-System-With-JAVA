// GymGUI.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class GymGUI extends JFrame {
    private JTextField txtId, txtName, txtLocation, txtPhone, txtEmail;
    private JRadioButton rdbMale, rdbFemale;
    private ButtonGroup genderGroup;
    private JComboBox<String> comboDobDay, comboDobMonth, comboDobYear;
    private JComboBox<String> comboMsDay, comboMsMonth, comboMsYear;
    private JTextField txtReferral, txtTrainer, txtPaidAmount;
    private JComboBox<String> comboPlan;
    private JTextField txtRegularPlanPrice, txtPremiumCharge, txtDiscountAmount, txtRemovalReason;
    private JButton btnAddRegular, btnAddPremium, btnActivate, btnDeactivate,
                    btnMarkAttendance, btnUpgradePlan, btnCalculateDiscount,
                    btnRevertRegular, btnRevertPremium, btnPayDue,
                    btnDisplay, btnClear, btnSaveToFile, btnReadFromFile;
    private ArrayList<GymMember> members;
    private JPanel topPanel, leftPanel, rightPanel, bottomPanel;

    public GymGUI() {
        super("Gym Management System - 24046536 Ujwal Sharma");
        members = new ArrayList<>();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // --- TOP PANEL ---
        topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createTitledBorder("Member Information"));
        topPanel.setBounds(10, 10, 960, 250);

        // Left: Personal Details
        leftPanel = new JPanel(new GridLayout(7, 2, 5, 5));
        leftPanel.setBorder(BorderFactory.createTitledBorder("Personal Details"));
        leftPanel.add(new JLabel("ID:"));           txtId = new JTextField(); leftPanel.add(txtId);
        leftPanel.add(new JLabel("Name:"));         txtName = new JTextField(); leftPanel.add(txtName);
        leftPanel.add(new JLabel("Location:"));     txtLocation = new JTextField(); leftPanel.add(txtLocation);
        leftPanel.add(new JLabel("Phone:"));        txtPhone = new JTextField(); leftPanel.add(txtPhone);
        leftPanel.add(new JLabel("Email:"));        txtEmail = new JTextField(); leftPanel.add(txtEmail);
        leftPanel.add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));
        rdbMale = new JRadioButton("Male"); rdbFemale = new JRadioButton("Female");
        genderGroup = new ButtonGroup(); genderGroup.add(rdbMale); genderGroup.add(rdbFemale);
        genderPanel.add(rdbMale); genderPanel.add(rdbFemale);
        leftPanel.add(genderPanel);
        leftPanel.add(new JLabel("DOB:"));
        JPanel dobPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));
        String[] days   = { "1","2","3","4","5","6","7","8","9","10",
                             "11","12","13","14","15","16","17","18","19","20",
                             "21","22","23","24","25","26","27","28","29","30","31" };
        String[] months = { "January","February","March","April","May","June",
                             "July","August","September","October","November","December" };
        String[] years  = { "1980","1981","1982","1983","1984","1985","1986","1987",
                             "1988","1989","1990","1991","1992","1993","1994","1995",
                             "1996","1997","1998","1999","2000" };
        comboDobDay   = new JComboBox<>(days);
        comboDobMonth = new JComboBox<>(months);
        comboDobYear  = new JComboBox<>(years);
        dobPanel.add(comboDobDay); dobPanel.add(comboDobMonth); dobPanel.add(comboDobYear);
        leftPanel.add(dobPanel);

        // Right: Membership Details
        rightPanel = new JPanel(new GridLayout(9, 2, 5, 5));
        rightPanel.setBorder(BorderFactory.createTitledBorder("Membership Details"));
        rightPanel.add(new JLabel("Membership Start Date:"));
        JPanel msPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 0));
        String[] msYears = { "2020","2021","2022","2023","2024","2025" };
        comboMsDay   = new JComboBox<>(days);
        comboMsMonth = new JComboBox<>(months);
        comboMsYear  = new JComboBox<>(msYears);
        msPanel.add(comboMsDay); msPanel.add(comboMsMonth); msPanel.add(comboMsYear);
        rightPanel.add(msPanel);

        rightPanel.add(new JLabel("Referral Source:"));    txtReferral         = new JTextField(); rightPanel.add(txtReferral);
        rightPanel.add(new JLabel("Trainer's Name:"));     txtTrainer          = new JTextField(); rightPanel.add(txtTrainer);
        rightPanel.add(new JLabel("Paid Amount:"));        txtPaidAmount       = new JTextField(); rightPanel.add(txtPaidAmount);
        rightPanel.add(new JLabel("Select Plan:"));        comboPlan           = new JComboBox<>(new String[]{"basic","standard","deluxe"}); rightPanel.add(comboPlan);
        rightPanel.add(new JLabel("Regular Plan Price:")); txtRegularPlanPrice = new JTextField("6500"); txtRegularPlanPrice.setEditable(false); rightPanel.add(txtRegularPlanPrice);
        rightPanel.add(new JLabel("Premium Plan Charge:"));txtPremiumCharge    = new JTextField("50000"); txtPremiumCharge.setEditable(false); rightPanel.add(txtPremiumCharge);
        rightPanel.add(new JLabel("Discount Amount:"));    txtDiscountAmount   = new JTextField("0"); txtDiscountAmount.setEditable(false); rightPanel.add(txtDiscountAmount);
        rightPanel.add(new JLabel("Removal Reason:"));     txtRemovalReason    = new JTextField(); rightPanel.add(txtRemovalReason);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        split.setResizeWeight(0.5); split.setOneTouchExpandable(true);
        topPanel.add(split, BorderLayout.CENTER);
        add(topPanel);

        // Bottom panel with buttons
        bottomPanel = new JPanel(new GridLayout(2, 7, 5, 5));
        bottomPanel.setBounds(10, 530, 960, 120);
        btnAddRegular        = new JButton("Add Regular Member");
        btnAddPremium        = new JButton("Add Premium Member");
        btnActivate          = new JButton("Activate Membership");
        btnDeactivate        = new JButton("Deactivate Membership");
        btnMarkAttendance    = new JButton("Mark Attendance");
        btnUpgradePlan       = new JButton("Upgrade Plan");
        btnCalculateDiscount = new JButton("Calculate Discount");
        btnRevertRegular     = new JButton("Revert Regular Member");
        btnRevertPremium     = new JButton("Revert Premium Member");
        btnPayDue            = new JButton("Pay Due Amount");
        btnDisplay           = new JButton("Display Members");
        btnClear             = new JButton("Clear Fields");
        btnSaveToFile        = new JButton("Save to File");
        btnReadFromFile      = new JButton("Read from File");
        bottomPanel.add(btnAddRegular);     bottomPanel.add(btnAddPremium);
        bottomPanel.add(btnActivate);       bottomPanel.add(btnDeactivate);
        bottomPanel.add(btnMarkAttendance); bottomPanel.add(btnUpgradePlan);
        bottomPanel.add(btnCalculateDiscount); bottomPanel.add(btnRevertRegular);
        bottomPanel.add(btnRevertPremium);  bottomPanel.add(btnPayDue);
        bottomPanel.add(btnDisplay);        bottomPanel.add(btnClear);
        bottomPanel.add(btnSaveToFile);     bottomPanel.add(btnReadFromFile);
        add(bottomPanel);

        // ========== Action Listeners ==========

        // Add Regular Member
        btnAddRegular.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtId.getText().trim().isEmpty() ||
                    txtName.getText().trim().isEmpty() ||
                    txtLocation.getText().trim().isEmpty() ||
                    txtPhone.getText().trim().isEmpty() ||
                    txtEmail.getText().trim().isEmpty() ||
                   (!rdbMale.isSelected() && !rdbFemale.isSelected()) ||
                    txtReferral.getText().trim().isEmpty())
                {
                    JOptionPane.showMessageDialog(null,
                        "Please fill all required fields for Regular Member.", 
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try {
                    int id = Integer.parseInt(txtId.getText().trim());
                    for (GymMember gm : members) {
                        if (gm.getId() == id) {
                            JOptionPane.showMessageDialog(null,
                                "Member ID already exists.", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                    String name     = txtName.getText().trim();
                    String location = txtLocation.getText().trim();
                    String phone    = txtPhone.getText().trim();
                    String email    = txtEmail.getText().trim();
                    String gender   = rdbMale.isSelected() ? "Male" : "Female";
                    String dob      = comboDobDay.getSelectedItem() + "-" +
                                      comboDobMonth.getSelectedItem() + "-" +
                                      comboDobYear.getSelectedItem();
                    String membershipStart = comboMsDay.getSelectedItem() + "-" +
                                             comboMsMonth.getSelectedItem() + "-" +
                                             comboMsYear.getSelectedItem();
                    String referral = txtReferral.getText().trim();
                    String plan     = comboPlan.getSelectedItem().toString();

                    RegularMember newMember = new RegularMember(
                        id, name, location, phone, email, gender,
                        dob, membershipStart, referral, plan
                    );
                    members.add(newMember);
                    txtRegularPlanPrice.setText(String.valueOf(newMember.getPrice()));
                    JOptionPane.showMessageDialog(null,
                        "Regular member added successfully.", 
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException ne) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter a valid numeric ID.", 
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Add Premium Member
        btnAddPremium.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtId.getText().trim().isEmpty() ||
                    txtName.getText().trim().isEmpty() ||
                    txtLocation.getText().trim().isEmpty() ||
                    txtPhone.getText().trim().isEmpty() ||
                    txtEmail.getText().trim().isEmpty() ||
                   (!rdbMale.isSelected() && !rdbFemale.isSelected()) ||
                    txtTrainer.getText().trim().isEmpty())
                {
                    JOptionPane.showMessageDialog(null,
                        "Please fill all required fields for Premium Member.", 
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try {
                    int id = Integer.parseInt(txtId.getText().trim());
                    for (GymMember gm : members) {
                        if (gm.getId() == id) {
                            JOptionPane.showMessageDialog(null,
                                "Member ID already exists.", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }
                    String name     = txtName.getText().trim();
                    String location = txtLocation.getText().trim();
                    String phone    = txtPhone.getText().trim();
                    String email    = txtEmail.getText().trim();
                    String gender   = rdbMale.isSelected() ? "Male" : "Female";
                    String dob      = comboDobDay.getSelectedItem() + "-" +
                                      comboDobMonth.getSelectedItem() + "-" +
                                      comboDobYear.getSelectedItem();
                    String membershipStart = comboMsDay.getSelectedItem() + "-" +
                                             comboMsMonth.getSelectedItem() + "-" +
                                             comboMsYear.getSelectedItem();
                    String trainer = txtTrainer.getText().trim();

                    PremiumMember newMember = new PremiumMember(
                        id, name, location, phone, email, gender,
                        dob, membershipStart, trainer
                    );
                    members.add(newMember);
                    JOptionPane.showMessageDialog(null,
                        "Premium member added successfully.", 
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException ne) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter a valid numeric ID.", 
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Activate Membership
        btnActivate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                changeActive(true);
            }
        });
        // Deactivate Membership
        btnDeactivate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                changeActive(false);
            }
        });

        // Mark Attendance
        btnMarkAttendance.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtId.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter Member ID to mark attendance.", 
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try {
                    int id = Integer.parseInt(txtId.getText().trim());
                    for (GymMember gm : members) {
                        if (gm.getId() == id) {
                            if (!gm.isActive()) {
                                JOptionPane.showMessageDialog(null,
                                    "Membership is not active.", 
                                    "Error", JOptionPane.ERROR_MESSAGE);
                                return;
                            }
                            gm.markAttendance();
                            JOptionPane.showMessageDialog(null,
                                "Attendance marked for ID: " + id +
                                ". Current Attendance: " + gm.getAttendance() +
                                (gm instanceof RegularMember
                                    ? ", Loyalty Points: " + gm.getLoyaltyPoints()
                                    : ""),
                                "Success", JOptionPane.INFORMATION_MESSAGE);
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(null,
                        "Member not found.", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException ne) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter a valid numeric ID.", 
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Upgrade Plan
        btnUpgradePlan.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtId.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter Member ID to upgrade plan.", 
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String newPlan = comboPlan.getSelectedItem().toString();
                try {
                    int id = Integer.parseInt(txtId.getText().trim());
                    for (GymMember gm : members) {
                        if (gm.getId() == id && gm instanceof RegularMember) {
                            RegularMember rm = (RegularMember) gm;
                            String msg = rm.upgradePlan(newPlan);
                            txtRegularPlanPrice.setText(String.valueOf(rm.getPrice()));
                            JOptionPane.showMessageDialog(null, msg, 
                                "Upgrade Plan", JOptionPane.INFORMATION_MESSAGE);
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(null,
                        "Regular member not found.", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException ne) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter a valid numeric ID.", 
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Calculate Discount
        btnCalculateDiscount.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtId.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter Member ID to calculate discount.", 
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try {
                    int id = Integer.parseInt(txtId.getText().trim());
                    for (GymMember gm : members) {
                        if (gm.getId() == id && gm instanceof PremiumMember) {
                            PremiumMember pm = (PremiumMember) gm;
                            String msg = pm.calculateDiscount();
                            txtDiscountAmount.setText(String.valueOf(pm.getDiscountAmount()));
                            JOptionPane.showMessageDialog(null, msg, 
                                "Calculate Discount", JOptionPane.INFORMATION_MESSAGE);
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(null,
                        "Premium member not found.", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException ne) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter a valid numeric ID.", 
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Pay Due Amount
        btnPayDue.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtId.getText().trim().isEmpty() || txtPaidAmount.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter Member ID and Paid Amount to pay due.", 
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try {
                    int id = Integer.parseInt(txtId.getText().trim());
                    double amt = Double.parseDouble(txtPaidAmount.getText().trim());
                    for (GymMember gm : members) {
                        if (gm.getId() == id && gm instanceof PremiumMember) {
                            PremiumMember pm = (PremiumMember) gm;
                            String msg = pm.payDueAmount(amt);
                            JOptionPane.showMessageDialog(null, msg, 
                                "Payment", JOptionPane.INFORMATION_MESSAGE);
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(null,
                        "Premium member not found.", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException ne) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter valid numeric values.", 
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Revert Regular Member
        btnRevertRegular.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtId.getText().trim().isEmpty() || txtRemovalReason.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter Member ID and Removal Reason to revert Regular Member.", 
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try {
                    int id = Integer.parseInt(txtId.getText().trim());
                    for (GymMember gm : members) {
                        if (gm.getId() == id && gm instanceof RegularMember) {
                            RegularMember rm = (RegularMember) gm;
                            rm.revertRegularMember(txtRemovalReason.getText().trim());
                            JOptionPane.showMessageDialog(null,
                                "Regular member reverted for ID: " + id, 
                                "Revert Member", JOptionPane.INFORMATION_MESSAGE);
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(null,
                        "Regular member not found.", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException ne) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter a valid numeric ID.", 
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Revert Premium Member
        btnRevertPremium.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (txtId.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter Member ID to revert Premium Member.", 
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try {
                    int id = Integer.parseInt(txtId.getText().trim());
                    for (GymMember gm : members) {
                        if (gm.getId() == id && gm instanceof PremiumMember) {
                            ((PremiumMember) gm).revertPremiumMember();
                            JOptionPane.showMessageDialog(null,
                                "Premium member reverted for ID: " + id, 
                                "Revert Member", JOptionPane.INFORMATION_MESSAGE);
                            return;
                        }
                    }
                    JOptionPane.showMessageDialog(null,
                        "Premium member not found.", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException ne) {
                    JOptionPane.showMessageDialog(null,
                        "Please enter a valid numeric ID.", 
                        "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Clear Fields
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                txtId.setText("");
                txtName.setText("");
                txtLocation.setText("");
                txtPhone.setText("");
                txtEmail.setText("");
                genderGroup.clearSelection();
                comboDobDay.setSelectedIndex(0);
                comboDobMonth.setSelectedIndex(0);
                comboDobYear.setSelectedIndex(0);
                comboMsDay.setSelectedIndex(0);
                comboMsMonth.setSelectedIndex(0);
                comboMsYear.setSelectedIndex(0);
                txtReferral.setText("");
                txtTrainer.setText("");
                txtPaidAmount.setText("");
                comboPlan.setSelectedIndex(0);
                txtRegularPlanPrice.setText("6500");
                txtRemovalReason.setText("");
                txtDiscountAmount.setText("0");
            }
        });

        // Save to File
btnSaveToFile.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        // ←— ADD THIS CHECK
        if (members.isEmpty()) {
            JOptionPane.showMessageDialog(
                null,
                "There are no members to save. Please add at least one member before saving.",
                "Save Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("members.txt"))) {
            for (GymMember gm : members) {
                bw.write("===================================\n");
                bw.write("Member ID: " + gm.getId() + "\n");
                bw.write("Name: " + gm.getName() + "\n");
                if (gm instanceof RegularMember) {
                    RegularMember rm = (RegularMember) gm;
                    bw.write("Type: Regular Member\n");
                    bw.write("Plan: " + rm.getPlan() + "\n");
                } else {
                    PremiumMember pm = (PremiumMember) gm;
                    bw.write("Type: Premium Member\n");
                    bw.write("Trainer: " + pm.getPersonalTrainer() + "\n");
                }
                bw.write("Attendance: "     + gm.getAttendance()   + "\n");
                bw.write("Loyalty Points: " + gm.getLoyaltyPoints() + "\n");
                bw.write("Active: " + gm.isActive() + "\n");
                bw.write("===================================\n\n");
            }
            JOptionPane.showMessageDialog(
                null,
                "Members saved to file successfully.",
                "Save to File",
                JOptionPane.INFORMATION_MESSAGE
            );
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(
                null,
                "Error saving to file: " + ex.getMessage(),
                "File Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
});


        // Read from File
        btnReadFromFile.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try (BufferedReader br = new BufferedReader(new FileReader("members.txt"))) {
                    String line;
                    StringBuilder fileContents = new StringBuilder();
                    while ((line = br.readLine()) != null) {
                        fileContents.append(line).append("\n");
                    }
                    JTextArea fileArea = new JTextArea(fileContents.toString());
                    fileArea.setEditable(false);
                    JFrame fileFrame = new JFrame("Saved Members");
                    fileFrame.setSize(600, 400);
                    fileFrame.getContentPane().add(new JScrollPane(fileArea));
                    fileFrame.setLocationRelativeTo(null);
                    fileFrame.setVisible(true);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null,
                        "Error reading from file: " + ex.getMessage(), 
                        "File Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Display Members
        btnDisplay.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame displayFrame = new JFrame("Member Details");
                displayFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                displayFrame.setLayout(new BorderLayout());

                JTextArea displayArea = new JTextArea();
                displayArea.setEditable(false);

                for (GymMember gm : members) {
                    displayArea.append("ID: " + gm.getId() + "\n");
                    displayArea.append("Name: " + gm.getName() + "\n");
                    displayArea.append("Location: " + gm.getLocation() + "\n");
                    displayArea.append("Phone: " + gm.getPhone() + "\n");
                    displayArea.append("Email: " + gm.getEmail() + "\n");
                    displayArea.append("Gender: " + gm.getGender() + "\n");
                    displayArea.append("DOB: " + gm.getDob() + "\n");
                    displayArea.append("Membership Start: " + gm.getMembershipStartDate() + "\n");
                    displayArea.append("Attendance: " + gm.getAttendance() + "\n");
                    displayArea.append("Loyalty Points: " + gm.getLoyaltyPoints() + "\n");

                    if (gm instanceof RegularMember) {
                        RegularMember rm = (RegularMember) gm;
                        displayArea.append("Referral: " + rm.getReferralSource() + "\n");
                        displayArea.append("Plan: " + rm.getPlan() + "\n");
                        displayArea.append("Price: " + rm.getPrice() + "\n");
                        if (!rm.getRemovalReason().isEmpty()) {
                            displayArea.append("Removal Reason: " + rm.getRemovalReason() + "\n");
                        }
                    } else {
                        PremiumMember pm = (PremiumMember) gm;
                        displayArea.append("Trainer: " + pm.getPersonalTrainer() + "\n");
                        displayArea.append("Charge: " + pm.getPremiumCharge() + "\n");
                        displayArea.append("Paid: " + pm.getPaidAmount() + "\n");
                        displayArea.append("Discount: " + pm.getDiscountAmount() + "\n");
                        displayArea.append("Full Payment: " + pm.isFullPayment() + "\n");
                    }

                    displayArea.append("--------------------------------\n");
                }

                JScrollPane scroll = new JScrollPane(displayArea);
                displayFrame.add(scroll, BorderLayout.CENTER);
                displayFrame.setSize(500, 600);
                displayFrame.setLocationRelativeTo(null);
                displayFrame.setVisible(true);
            }
        });

        // Resize behavior
        addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                int w = getContentPane().getWidth(), h = getContentPane().getHeight();
                topPanel.setBounds(10, 10, w - 20, h / 3);
                bottomPanel.setBounds(10, (2 * h / 3) + 30, w - 20, h / 3 - 40);
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void changeActive(boolean activate) {
        if (txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                "Please enter Member ID.", 
                "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            for (GymMember gm : members) {
                if (gm.getId() == id) {
                    if (activate) gm.activateMembership();
                    else         gm.deactivateMembership();
                    JOptionPane.showMessageDialog(null,
                        (activate ? "Activated " : "Deactivated ") + "membership for ID: " + id,
                        "Status", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
            }
            JOptionPane.showMessageDialog(null,
                "Member not found.", 
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ne) {
            JOptionPane.showMessageDialog(null,
                "Please enter a valid numeric ID.", 
                "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new GymGUI();
    }
}
