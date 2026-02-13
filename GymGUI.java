 
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.awt.event.*;
import java.io.*;



/*
 * Main class for the Gym GUI application.
 * This class provides a user interface to manage gym members including:
 * - Adding regular and premium members
 * - Activating/deactivating memberships
 * - Tracking attendance
 * - Upgrading plans
 * - Calculating discounts
 * - Saving/loading data to/from files
 */
public class GymGUI {
    // ArrayList to store all gym members
    private ArrayList<GymMember> members = new ArrayList<>();
    
    // GUI components for the interface
    private JFrame guiFrame; // Main window
    private JPanel homePanel; // Panel to hold all components
    private JLabel id, name, location, phone, email, referralSource, trainersName, 
                   removalReason, gender, dob, membershipStartDate, paidAmount, 
                   planLabel, regularPriceLabel, premiumChargeLabel, discountAmountLabel; // Labels for member information fields
    private JTextField idTF, nameTF, locationTF, phoneTF, emailTF, paidAmountTF, 
                       trainersNameTF, referralSourceTF, regularPriceTF, premiumChargeTF, 
                       discountAmountTF; // Text fields for user input
    private JTextArea removalReasonTA; // Text area for removal reason
    private JButton addRegularBtn, addPremiumBtn, activateBtn, deactivateBtn, attendanceBtn, 
                    upgradeBtn, displayBtn, saveBtn, clearBtn, revertRegularBtn, 
                    revertPremiumBtn, calculateDiscountBtn, payDueAmountBtn, readFromFileBtn; // Buttons for actions
    private JRadioButton maleRadio, femaleRadio; // Radio buttons for gender selection
    private JComboBox<String> dobDay, dobMonth, dobYear, msDay, msMonth, msYear, planCombo; // Dropdowns for date and plan selection

    /* 
     * Constructor to set up the GUI
     * Creates the main window, panel, and all input fields and buttons
     */
    public GymGUI() {
        // Create the main window with a title
        guiFrame = new JFrame("24046373 Danish Ansari");
        guiFrame.setSize(900, 650); // Set window size to 900x650 pixels
        guiFrame.setResizable(false); // Prevent resizing the window
        guiFrame.setLayout(null); // Use custom layout
        guiFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close app when window is closed

        // Create the main panel to hold components
        homePanel = new JPanel();
        homePanel.setBounds(10, 10, 860, 590); // Set panel size and position
        homePanel.setLayout(null); // Use custom layout for panel

        /* 
         * Set up labels and text fields for member details
         * These collect ID, email, name, phone, etc.
         */
        // Member ID label and text field
        id = new JLabel("Member ID:");
        id.setBounds(30, 20, 100, 25);
        homePanel.add(id);

        idTF = new JTextField();
        idTF.setBounds(130, 20, 150, 25);
        homePanel.add(idTF);

        // Email label and text field
        email = new JLabel("Email:");
        email.setBounds(420, 20, 100, 25);
        homePanel.add(email);

        emailTF = new JTextField();
        emailTF.setBounds(520, 20, 200, 25);
        homePanel.add(emailTF);

        // Name label and text field
        name = new JLabel("Name:");
        name.setBounds(30, 60, 100, 25);
        homePanel.add(name);

        nameTF = new JTextField();
        nameTF.setBounds(130, 60, 150, 25);
        homePanel.add(nameTF);

        // Phone label and text field
        phone = new JLabel("Phone:");
        phone.setBounds(420, 60, 100, 25);
        homePanel.add(phone);

        phoneTF = new JTextField();
        phoneTF.setBounds(520, 60, 200, 25);
        homePanel.add(phoneTF);

        // Location label and text field
        location = new JLabel("Location:");
        location.setBounds(30, 100, 100, 25);
        homePanel.add(location);

        locationTF = new JTextField();
        locationTF.setBounds(130, 100, 150, 25);
        homePanel.add(locationTF);

        // Referral source label and text field
        referralSource = new JLabel("Referral Source:");
        referralSource.setBounds(420, 100, 100, 25);
        homePanel.add(referralSource);

        referralSourceTF = new JTextField();
        referralSourceTF.setBounds(520, 100, 200, 25);
        homePanel.add(referralSourceTF);

        // Paid amount label and text field
        paidAmount = new JLabel("Paid Amount:");
        paidAmount.setBounds(30, 140, 100, 25);
        homePanel.add(paidAmount);

        paidAmountTF = new JTextField();
        paidAmountTF.setBounds(130, 140, 150, 25);
        homePanel.add(paidAmountTF);

        // Trainer's name label and text field
        trainersName = new JLabel("Trainer's Name:");
        trainersName.setBounds(420, 140, 100, 25);
        homePanel.add(trainersName);

        trainersNameTF = new JTextField();
        trainersNameTF.setBounds(520, 140, 200, 25);
        homePanel.add(trainersNameTF);

        // Gender label and radio buttons
        gender = new JLabel("Gender:");
        gender.setBounds(30, 180, 100, 25);
        homePanel.add(gender);

        maleRadio = new JRadioButton("Male");
        maleRadio.setBounds(130, 180, 70, 25);
        homePanel.add(maleRadio);

        femaleRadio = new JRadioButton("Female");
        femaleRadio.setBounds(210, 180, 80, 25);
        homePanel.add(femaleRadio);

        // Group radio buttons to allow only one selection
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);

        // Date of birth label and dropdowns
        dob = new JLabel("DOB:");
        dob.setBounds(30, 220, 100, 25);
        homePanel.add(dob);

        // Create arrays for days, months, and years for DOB
        String[] dates = new String[31];
        for (int i = 0; i < 31; i++) {
            dates[i] = String.valueOf(i + 1); // Days 1 to 31
        }
        String[] months = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        String[] years = new String[60];
        for (int i = 0; i < 60; i++) {
            years[i] = String.valueOf(1947 + i); // Years 1947 to 2006
        }

        // Add DOB dropdowns
        dobDay = new JComboBox<>(dates);
        dobDay.setBounds(130, 220, 60, 25);
        homePanel.add(dobDay);

        dobMonth = new JComboBox<>(months);
        dobMonth.setBounds(200, 220, 70, 25);
        homePanel.add(dobMonth);

        dobYear = new JComboBox<>(years);
        dobYear.setBounds(280, 220, 80, 25);
        homePanel.add(dobYear);

        // Membership start date label and dropdowns
        membershipStartDate = new JLabel("Start Date:");
        membershipStartDate.setBounds(420, 220, 100, 25);
        homePanel.add(membershipStartDate);

        // Create years array for membership start date
        String[] membershipYears = new String[35];
        for (int i = 0; i < 35; i++) {
            membershipYears[i] = String.valueOf(2020 + i); // Years 2020 to 2054
        }

        // Add membership start date dropdowns
        msDay = new JComboBox<>(dates);
        msDay.setBounds(520, 220, 60, 25);
        homePanel.add(msDay);

        msMonth = new JComboBox<>(months);
        msMonth.setBounds(590, 220, 70, 25);
        homePanel.add(msMonth);

        msYear = new JComboBox<>(membershipYears);
        msYear.setBounds(670, 220, 70, 25);
        homePanel.add(msYear);

        // Plan label and dropdown
        planLabel = new JLabel("Plan:");
        planLabel.setBounds(420, 260, 100, 25);
        homePanel.add(planLabel);

        String[] plans = {"--Select a Plan--", "Basic", "Standard", "Deluxe"};
        planCombo = new JComboBox<>(plans);
        planCombo.setBounds(520, 260, 150, 25);
        homePanel.add(planCombo);

        // Removal reason label and text area
        removalReason = new JLabel("Removal Reason:");
        removalReason.setBounds(30, 300, 100, 25);
        homePanel.add(removalReason);

        removalReasonTA = new JTextArea("");
        removalReasonTA.setBounds(130, 300, 590, 60);
        removalReasonTA.setLineWrap(true); // Wrap text to next line
        removalReasonTA.setWrapStyleWord(true); // Wrap at word boundaries
        homePanel.add(removalReasonTA);

        /* 
         * Set up non-editable fields for prices and discounts
         * These show regular price, premium charge, and discount amount
         */
        // Regular price label and text field
        regularPriceLabel = new JLabel("Regular Price:");
        regularPriceLabel.setBounds(30, 370, 100, 25);
        homePanel.add(regularPriceLabel);

        regularPriceTF = new JTextField("0.0");
        regularPriceTF.setBounds(130, 370, 150, 25);
        regularPriceTF.setEditable(false); // Cannot edit this field
        homePanel.add(regularPriceTF);

        // Premium charge label and text field
        premiumChargeLabel = new JLabel("Premium Charge:");
        premiumChargeLabel.setBounds(420, 370, 100, 25);
        homePanel.add(premiumChargeLabel);

        premiumChargeTF = new JTextField("50000.0");
        premiumChargeTF.setBounds(520, 370, 150, 25);
        premiumChargeTF.setEditable(false); // Cannot edit this field
        homePanel.add(premiumChargeTF);

        // Discount amount label and text field
        discountAmountLabel = new JLabel("Discount Amount:");
        discountAmountLabel.setBounds(30, 410, 100, 25);
        homePanel.add(discountAmountLabel);

        discountAmountTF = new JTextField("0.0");
        discountAmountTF.setBounds(130, 410, 150, 25);
        discountAmountTF.setEditable(false); // Cannot edit this field
        homePanel.add(discountAmountTF);

        /* 
         * Create buttons for user actions
         * These buttons handle adding members, marking attendance, etc.
         */
        // Button to add a regular member
        addRegularBtn = new JButton("Add Regular Member");
        addRegularBtn.setBounds(30, 450, 160, 30);
        homePanel.add(addRegularBtn);

        // Button to add a premium member
        addPremiumBtn = new JButton("Add Premium Member");
        addPremiumBtn.setBounds(200, 450, 160, 30);
        homePanel.add(addPremiumBtn);

        // Button to activate a membership
        activateBtn = new JButton("Activate Membership");
        activateBtn.setBounds(370, 450, 160, 30);
        homePanel.add(activateBtn);

        // Button to deactivate a membership
        deactivateBtn = new JButton("Deactivate Membership");
        deactivateBtn.setBounds(540, 450, 200, 30);
        homePanel.add(deactivateBtn);

        // Button to mark attendance
        attendanceBtn = new JButton("Mark Attendance");
        attendanceBtn.setBounds(30, 490, 160, 30);
        homePanel.add(attendanceBtn);

        // Button to upgrade a membership plan
        upgradeBtn = new JButton("Upgrade Plan");
        upgradeBtn.setBounds(200, 490, 160, 30);
        homePanel.add(upgradeBtn);

        // Button to calculate discount for premium members
        calculateDiscountBtn = new JButton("Calculate Discount");
        calculateDiscountBtn.setBounds(370, 490, 160, 30);
        homePanel.add(calculateDiscountBtn);

        // Button to pay due amount for premium members
        payDueAmountBtn = new JButton("Pay Due Amount");
        payDueAmountBtn.setBounds(540, 490, 160, 30);
        homePanel.add(payDueAmountBtn);

        // Button to display all members
        displayBtn = new JButton("Display");
        displayBtn.setBounds(30, 530, 100, 30);
        homePanel.add(displayBtn);

        // Button to save members to a file
        saveBtn = new JButton("Save to File");
        saveBtn.setBounds(140, 530, 110, 30);
        homePanel.add(saveBtn);

        // Button to clear all input fields
        clearBtn = new JButton("Clear");
        clearBtn.setBounds(260, 530, 100, 30);
        homePanel.add(clearBtn);

        // Button to revert a regular member
        revertRegularBtn = new JButton("Revert Regular");
        revertRegularBtn.setBounds(370, 530, 130, 30);
        homePanel.add(revertRegularBtn);

        // Button to revert a premium member
        revertPremiumBtn = new JButton("Revert Premium");
        revertPremiumBtn.setBounds(510, 530, 130, 30);
        homePanel.add(revertPremiumBtn);

        // Button to read member data from a file
        readFromFileBtn = new JButton("Read from File");
        readFromFileBtn.setBounds(650, 530, 130, 30);
        homePanel.add(readFromFileBtn);

        /* 
         * Add actions for all buttons
         * Each button has a function when clicked
         */
        // Action for adding a regular member
        addRegularBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Hide trainer fields and show plan dropdown
                trainersName.setVisible(false);
                trainersNameTF.setVisible(false);
                planLabel.setVisible(true);
                planCombo.setVisible(true);
                
                // Get input data from fields
                String idText = idTF.getText().trim();
                String name = nameTF.getText().trim();
                String location = locationTF.getText().trim();
                String phone = phoneTF.getText().trim();
                String email = emailTF.getText().trim();
                String referralSource = referralSourceTF.getText().trim();
                String gender = maleRadio.isSelected() ? "Male" : femaleRadio.isSelected() ? "Female" : "";
                String removalReason = removalReasonTA.getText().trim();
                String membershipStartDate = msDay.getSelectedItem() + "/" + msMonth.getSelectedItem() + "/" + msYear.getSelectedItem();
                String selectedPlan = (String) planCombo.getSelectedItem();
                String dob = dobDay.getSelectedItem() + "/" + dobMonth.getSelectedItem() + "/" + dobYear.getSelectedItem();
                
                // Check if required fields are filled
                if (idText.isEmpty() || name.isEmpty() || location.isEmpty() || phone.isEmpty() ||
                    email.isEmpty() || referralSource.isEmpty() || gender.isEmpty()) {
                    JOptionPane.showMessageDialog(homePanel, "Please fill all required fields.", "Missing Info", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                // Check if a plan is selected
                if (selectedPlan.equals("--Select a Plan--")) {
                    JOptionPane.showMessageDialog(homePanel, "Please select a plan.", "Missing Plan", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                // Check email format
                if (!email.contains("@") || !email.contains(".")) {
                    JOptionPane.showMessageDialog(homePanel, "Invalid email format.", "Invalid Email", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                // Check phone number (must be 10 digits)
                if (!phone.matches("\\d{10}")) {
                    JOptionPane.showMessageDialog(homePanel, "Phone number must be 10 digits.", "Invalid Phone", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Check if ID is already used
                for (GymMember m : members) {
                    if (m.get_Id().equals(idText)) {
                        JOptionPane.showMessageDialog(homePanel, "This ID already exists!", "Duplicate ID", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                }
                
                // Try to add the regular member
                try {
                    RegularMember member = new RegularMember(idText, name, location, phone, email, gender, dob, membershipStartDate, referralSource, removalReason, selectedPlan);
                    members.add(member); // Add to list
                    regularPriceTF.setText(String.valueOf(member.getPrice())); // Show price
                    JOptionPane.showMessageDialog(homePanel, "Regular Member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(homePanel, "Failed to add member. Please check your inputs.", "Error", JOptionPane.ERROR_MESSAGE);
                    // Print error for debugging
                    System.err.println("Error adding member: " + ex.getMessage());
                }
            }
        });

        // Action for adding a premium member
        addPremiumBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Show trainer fields and hide plan dropdown
                trainersName.setVisible(true);
                trainersNameTF.setVisible(true);
                planLabel.setVisible(false);
                planCombo.setVisible(false);
                
                // Get input data from fields
                String idText = idTF.getText().trim();
                String name = nameTF.getText().trim();
                String location = locationTF.getText().trim();
                String phone = phoneTF.getText().trim();
                String email = emailTF.getText().trim();
                String trainersName = trainersNameTF.getText().trim();
                String gender = maleRadio.isSelected() ? "Male" : femaleRadio.isSelected() ? "Female" : "";
                String dob = dobDay.getSelectedItem() + "/" + dobMonth.getSelectedItem() + "/" + dobYear.getSelectedItem();
                String membershipStartDate = msDay.getSelectedItem() + "/" + msMonth.getSelectedItem() + "/" + msYear.getSelectedItem();
                
                // Check if required fields are filled
                if (idText.isEmpty() || name.isEmpty() || location.isEmpty() || phone.isEmpty() ||
                    email.isEmpty() || trainersName.isEmpty() || gender.isEmpty()) {
                    JOptionPane.showMessageDialog(homePanel, "Please fill all required fields.", "Missing Info", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                // Check email format
                if (!email.contains("@") || !email.contains(".")) {
                    JOptionPane.showMessageDialog(homePanel, "Invalid email format.", "Invalid Email", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                // Check phone number (must be 10 digits)
                if (!phone.matches("\\d{10}")) {
                    JOptionPane.showMessageDialog(homePanel, "Phone number must be 10 digits.", "Invalid Phone", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // Check if ID is already used
                for (GymMember m : members) {
                    if (m.get_Id().equals(idText)) {
                        JOptionPane.showMessageDialog(homePanel, "This ID already exists!", "Duplicate ID", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                }
                
                // Try to add the premium member
                try {
                    PremiumMember premium = new PremiumMember(idText, name, location, phone, email, gender, dob, membershipStartDate, trainersName);
                    members.add(premium); // Add to list
                    premiumChargeTF.setText(String.valueOf(premium.premiumCharge())); // Show premium charge
                    JOptionPane.showMessageDialog(homePanel, "Premium Member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(homePanel, "Failed to add premium member. Please check your inputs.", "Error", JOptionPane.ERROR_MESSAGE);
                    // Print error for debugging
                    System.err.println("Error adding premium member: " + ex.getMessage());
                }
            }
        });

        // Action for activating a membership
        activateBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get member ID
                String idText = idTF.getText().trim();
                
                // Check if ID is provided
                if (idText.isEmpty()) {
                    JOptionPane.showMessageDialog(homePanel, "Please enter a Member ID.", "Missing ID", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // Find and activate the member
                boolean found = false;
                for (GymMember member : members) {
                    if (member.get_Id().equals(idText)) {
                        member.activateMembership(); // Activate membership
                        found = true;
                        JOptionPane.showMessageDialog(homePanel, "Membership activated for " + member.get_Name(), "Success", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }
                }
                
                // Show error if member not found
                if (!found) {
                    JOptionPane.showMessageDialog(homePanel, "No member found with that ID.", "Not Found", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Action for deactivating a membership
        deactivateBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get member ID
                String idText = idTF.getText().trim();
                
                // Check if ID is provided
                if (idText.isEmpty()) {
                    JOptionPane.showMessageDialog(homePanel, "Please enter a Member ID.", "Missing ID", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // Find and deactivate the member
                boolean found = false;
                for (GymMember member : members) {
                    if (member.get_Id().equals(idText)) {
                        member.deactivateMembership(); // Deactivate membership
                        found = true;
                        JOptionPane.showMessageDialog(homePanel, "Membership deactivated for " + member.get_Name(), "Success", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }
                }
                
                // Show error if member not found
                if (!found) {
                    JOptionPane.showMessageDialog(homePanel, "No member found with that ID.", "Not Found", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Action for marking attendance
        attendanceBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get member ID
                String idText = idTF.getText().trim();
                
                // Check if ID is provided
                if (idText.isEmpty()) {
                    JOptionPane.showMessageDialog(homePanel, "Please enter a Member ID.", "Missing ID", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // Find and mark attendance
                boolean found = false;
                for (GymMember member : members) {
                    if (member.get_Id().equals(idText)) {
                        // Check if member is active
                        if (!member.get_ActiveStatus()) {
                            JOptionPane.showMessageDialog(homePanel, "Member is inactive. Cannot mark attendance.", "Inactive Member", JOptionPane.WARNING_MESSAGE);
                            return;
                        }
                        member.markAttendance(); // Mark attendance
                        found = true;
                        JOptionPane.showMessageDialog(homePanel, "Attendance marked for " + member.get_Name(), "Success", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }
                }
                
                // Show error if member not found
                if (!found) {
                    JOptionPane.showMessageDialog(homePanel, "No member found with that ID.", "Not Found", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Action for upgrading a membership plan
        upgradeBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get member ID and selected plan
                String idText = idTF.getText().trim();
                String selectedPlan = (String) planCombo.getSelectedItem();
                
                // Check if ID and plan are provided
                if (idText.isEmpty()) {
                    JOptionPane.showMessageDialog(homePanel, "Please enter a Member ID.", "Missing ID", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (selectedPlan.equals("--Select a Plan--")) {
                    JOptionPane.showMessageDialog(homePanel, "Please select a plan.", "Missing Plan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Find and upgrade the member
                boolean found = false;
                for (GymMember member : members) {
                    if (member.get_Id().equals(idText)) {
                        // Check if member is a regular member
                        if (!(member instanceof RegularMember)) {
                            JOptionPane.showMessageDialog(homePanel, "Member is not a Regular Member.", "Invalid Member Type", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        // Check if member is active
                        if (!member.get_ActiveStatus()) {
                            JOptionPane.showMessageDialog(homePanel, "Member is inactive. Cannot upgrade plan.", "Inactive Member", JOptionPane.WARNING_MESSAGE);
                            return;
                        }
                        RegularMember regular = (RegularMember) member;
                        // Check if eligible for upgrade
                        if (!regular.isEligibleForUpgrade()) {
                            JOptionPane.showMessageDialog(homePanel, "Member is not eligible for upgrade.", "Eligibility Error", JOptionPane.WARNING_MESSAGE);
                            return;
                        }
                        String result = regular.upgradePlan(selectedPlan); // Upgrade plan
                        regularPriceTF.setText(String.valueOf(regular.getPrice())); // Update price
                        found = true;
                        JOptionPane.showMessageDialog(homePanel, result, "Success", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }
                }
                
                // Show error if member not found
                if (!found) {
                    JOptionPane.showMessageDialog(homePanel, "No member found with that ID.", "Not Found", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Action for calculating discount for premium members
        calculateDiscountBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get member ID
                String idText = idTF.getText().trim();
                
                // Check if ID is provided
                if (idText.isEmpty()) {
                    JOptionPane.showMessageDialog(homePanel, "Please enter a Member ID.", "Missing ID", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // Find and calculate discount
                boolean found = false;
                for (GymMember member : members) {
                    if (member.get_Id().equals(idText)) {
                        // Check if member is a premium member
                        if (!(member instanceof PremiumMember)) {
                            JOptionPane.showMessageDialog(homePanel, "Member is not a Premium Member.", "Invalid Member Type", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        PremiumMember premium = (PremiumMember) member;
                        premium.calculateDiscount(); // Calculate discount
                        discountAmountTF.setText(String.valueOf(premium.getdiscountAmount())); // Show discount
                        found = true;
                        JOptionPane.showMessageDialog(homePanel, "Discount calculated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }
                }
                
                // Show error if member not found
                if (!found) {
                    JOptionPane.showMessageDialog(homePanel, "No member found with that ID.", "Not Found", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Action for paying due amount for premium members
        payDueAmountBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get member ID and payment amount
                String idText = idTF.getText().trim();
                String amountText = paidAmountTF.getText().trim();
                
                // Check if ID and amount are provided
                if (idText.isEmpty()) {
                    JOptionPane.showMessageDialog(homePanel, "Please enter a Member ID.", "Missing ID", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (amountText.isEmpty()) {
                    JOptionPane.showMessageDialog(homePanel, "Please enter an amount.", "Missing Amount", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Check if amount is valid
                double amount;
                try {
                    amount = Double.parseDouble(amountText);
                    if (amount <= 0) {
                        JOptionPane.showMessageDialog(homePanel, "Amount must be positive.", "Invalid Amount", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(homePanel, "Invalid amount format.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // Find and process payment
                boolean found = false;
                for (GymMember member : members) {
                    if (member.get_Id().equals(idText)) {
                        // Check if member is a premium member
                        if (!(member instanceof PremiumMember)) {
                            JOptionPane.showMessageDialog(homePanel, "Member is not a Premium Member.", "Invalid Member Type", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        PremiumMember premium = (PremiumMember) member;
                        String result = premium.payDueAmount(amount); // Process payment
                        premiumChargeTF.setText(String.valueOf(premium.premiumCharge())); // Update charge
                        discountAmountTF.setText(String.valueOf(premium.getdiscountAmount())); // Update discount
                        found = true;
                        JOptionPane.showMessageDialog(homePanel, result, "Success", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }
                }
                
                // Show error if member not found
                if (!found) {
                    JOptionPane.showMessageDialog(homePanel, "No member found with that ID.", "Not Found", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Action for displaying all members
        displayBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Check if there are members to show
                if (members.isEmpty()) {
                    JOptionPane.showMessageDialog(homePanel, "No members to display.", "Empty", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                
                // Build a string with all member details
                StringBuilder details = new StringBuilder();
                for (GymMember member : members) {
                    details.append("ID: ").append(member.get_Id()).append("\n");
                    details.append("Name: ").append(member.get_Name()).append("\n");
                    details.append("Type: ").append(member instanceof PremiumMember ? "Premium" : "Regular").append("\n");
                    details.append("Email: ").append(member.get_Email()).append("\n");
                    details.append("Location: ").append(member.get_Location()).append("\n");
                    details.append("Gender: ").append(member.get_Gender()).append("\n");
                    details.append("DOB: ").append(member.get_DOB()).append("\n");
                    details.append("Membership Start Date: ").append(member.get_MembershipStartDate()).append("\n");
                    details.append("Attendance: ").append(String.valueOf(member.get_markAttendance())).append("\n");
                    details.append("Loyalty Points: ").append(String.valueOf(member.get_LoyalityPoints())).append("\n");
                    details.append("Status: ").append(member.get_ActiveStatus() ? "Active" : "Inactive").append("\n");
                    if (member instanceof RegularMember) {
                        RegularMember regular = (RegularMember) member;
                        details.append("Plan: ").append(regular.getPlan()).append("\n");
                        details.append("Price: ").append(String.valueOf(regular.getPrice())).append("\n");
                        details.append("Referral Source: ").append(regular.getReferralSource()).append("\n");
                        details.append("Removal Reason: ").append(regular.getRemovalReason()).append("\n");
                    } else if (member instanceof PremiumMember) {
                        PremiumMember premium = (PremiumMember) member;
                        details.append("Personal Trainer: ").append(premium.getPersonalTrainer()).append("\n");
                        details.append("Premium Charge: ").append(String.valueOf(premium.premiumCharge())).append("\n");
                        details.append("Paid Amount: ").append(String.valueOf(premium.getpaidAmount())).append("\n");
                        details.append("Full Payment: ").append(String.valueOf(premium.getFullpayment())).append("\n");
                        details.append("Discount Amount: ").append(String.valueOf(premium.getdiscountAmount())).append("\n");
                    }
                    details.append("\n");
                }
                
                // Show details in a new window
                JTextArea area = new JTextArea(details.toString());
                area.setLineWrap(true); // Wrap text
                area.setWrapStyleWord(true); // Wrap at words
                area.setEditable(false); // Cannot edit
                JScrollPane scroll = new JScrollPane(area);
                scroll.setPreferredSize(new Dimension(500, 400));
                JFrame displayWindow = new JFrame("All Member Details");
                displayWindow.setSize(600, 500);
                displayWindow.add(scroll);
                displayWindow.setVisible(true);
            }
        });

        // Action for saving members to a file
        saveBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Check if there are members to save
                if (members.isEmpty()) {
                    JOptionPane.showMessageDialog(homePanel, "No members to save. Please add a member first.", "Empty Data", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                // Write member data to file
                try (PrintWriter writer = new PrintWriter(new FileWriter("MemberDetails.txt"))) {
                    // Write header
                    writer.println(String.format("%-10s %-15s %-15s %-15s %-25s %-20s %-10s %-10s %-10s %-15s %-10s %-15s %-15s %-15s",
                        "ID", "Name", "Location", "Phone", "Email", "Start Date", "Plan", "Price", "Attendance", 
                        "Loyalty Pts", "Active", "Full Payment", "Discount", "Paid Amt"));
                    // Write each member's data
                    for (GymMember member : members) {
                        String plan = member instanceof RegularMember ? ((RegularMember) member).getPlan() : "N/A";
                        String price = member instanceof RegularMember ? String.valueOf(((RegularMember) member).getPrice()) : "N/A";
                        String fullPayment = member instanceof PremiumMember ? String.valueOf(((PremiumMember) member).getFullpayment()) : "N/A";
                        String discount = member instanceof PremiumMember ? String.valueOf(((PremiumMember) member).getdiscountAmount()) : "N/A";
                        String paidAmt = member instanceof PremiumMember ? String.valueOf(((PremiumMember) member).getpaidAmount()) : "N/A";
                        writer.println(String.format("%-10s %-15s %-15s %-15s %-25s %-20s %-10s %-10s %-10s %-15s %-10s %-15s %-15s %-15s",
                            member.get_Id(), member.get_Name(), member.get_Location(), member.get_Phone(), member.get_Email(),
                            member.get_MembershipStartDate(), plan, price, String.valueOf(member.get_markAttendance()), String.valueOf(member.get_LoyalityPoints()),
                            String.valueOf(member.get_ActiveStatus()), fullPayment, discount, paidAmt));
                    }
                    JOptionPane.showMessageDialog(homePanel, "Member details saved to file successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(homePanel, "Error saving to file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                } catch (SecurityException ex) {
                    JOptionPane.showMessageDialog(homePanel, "Permission denied: Unable to write to file: " + ex.getMessage(), "Security Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Action for clearing all input fields
        clearBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Reset all input fields to empty or default
                idTF.setText("");
                nameTF.setText("");
                locationTF.setText("");
                phoneTF.setText("");
                emailTF.setText("");
                paidAmountTF.setText("");
                trainersNameTF.setText("");
                referralSourceTF.setText("");
                removalReasonTA.setText("");
                maleRadio.setSelected(false);
                femaleRadio.setSelected(false);
                dobDay.setSelectedIndex(0);
                dobMonth.setSelectedIndex(0);
                dobYear.setSelectedIndex(0);
                msDay.setSelectedIndex(0);
                msMonth.setSelectedIndex(0);
                msYear.setSelectedIndex(0);
                planCombo.setSelectedIndex(0);
                regularPriceTF.setText("0.0");
                premiumChargeTF.setText("50000.0");
                discountAmountTF.setText("0.0");
                // Show all fields
                trainersName.setVisible(true);
                trainersNameTF.setVisible(true);
                planLabel.setVisible(true);
                planCombo.setVisible(true);
            }
        });

        // Action for reverting a regular member
        revertRegularBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get member ID and removal reason
                String idText = idTF.getText().trim();
                String removalReason = removalReasonTA.getText().trim();
                
                // Check if ID and reason are provided
                if (idText.isEmpty()) {
                    JOptionPane.showMessageDialog(homePanel, "Please enter a Member ID.", "Missing ID", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (removalReason.isEmpty()) {
                    JOptionPane.showMessageDialog(homePanel, "Please enter a removal reason.", "Missing Reason", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Find and revert the regular member
                boolean found = false;
                for (GymMember member : members) {
                    if (member.get_Id().equals(idText)) {
                        // Check if member is a regular member
                        if (!(member instanceof RegularMember)) {
                            JOptionPane.showMessageDialog(homePanel, "Member is not a Regular Member.", "Invalid Member Type", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        RegularMember regular = (RegularMember) member;
                        regular.revertRegularMember(removalReason); // Revert member
                        regularPriceTF.setText(String.valueOf(regular.getPrice())); // Update price
                        found = true;
                        JOptionPane.showMessageDialog(homePanel, "Regular Member reverted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }
                }
                
                // Show error if member not found
                if (!found) {
                    JOptionPane.showMessageDialog(homePanel, "No member found with that ID.", "Not Found", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Action for reverting a premium member
        revertPremiumBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get member ID
                String idText = idTF.getText().trim();
                
                // Check if ID is provided
                if (idText.isEmpty()) {
                    JOptionPane.showMessageDialog(homePanel, "Please enter a Member ID.", "Missing ID", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Find and revert the premium member
                boolean found = false;
                for (GymMember member : members) {
                    if (member.get_Id().equals(idText)) {
                        // Check if member is a premium member
                        if (!(member instanceof PremiumMember)) {
                            JOptionPane.showMessageDialog(homePanel, "Member is not a Premium Member.", "Invalid Member Type", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        PremiumMember premium = (PremiumMember) member;
                        premium.revertPremiumMember(); // Revert member
                        premiumChargeTF.setText(String.valueOf(premium.premiumCharge())); // Update charge
                        discountAmountTF.setText(String.valueOf(premium.getdiscountAmount())); // Update discount
                        found = true;
                        JOptionPane.showMessageDialog(homePanel, "Premium Member reverted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                        break;
                    }
                }
                
                // Show error if member not found
                if (!found) {
                    JOptionPane.showMessageDialog(homePanel, "No member found with that ID.", "Not Found", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Action for reading member data from a file
        readFromFileBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Check if members exist
                if (members.isEmpty()) {
                    JOptionPane.showMessageDialog(homePanel, "No members available. Please add a member first.", "Empty Data", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                // Check if file exists
                File file = new File("MemberDetails.txt");
                if (!file.exists()) {
                    JOptionPane.showMessageDialog(homePanel, "No file found. Please save data first.", "File Not Found", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                // Read and show file contents
                StringBuilder details = new StringBuilder();
                try (BufferedReader reader = new BufferedReader(new FileReader("MemberDetails.txt"))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        details.append(line).append("\n");
                    }
                    // Show file contents in a new window
                    JTextArea area = new JTextArea(details.toString());
                    area.setLineWrap(true); // Wrap text
                    area.setWrapStyleWord(true); // Wrap at words
                    area.setEditable(false); // Cannot edit
                    JScrollPane scroll = new JScrollPane(area);
                    scroll.setPreferredSize(new Dimension(500, 400));
                    JFrame displayWindow = new JFrame("Member Details from File");
                    displayWindow.setSize(600, 500);
                    displayWindow.add(scroll);
                    displayWindow.setVisible(true);
                    JOptionPane.showMessageDialog(homePanel, "Member details read from file successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(homePanel, "Error reading from file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                } catch (SecurityException ex) {
                    JOptionPane.showMessageDialog(homePanel, "Permission denied: Unable to read file: " + ex.getMessage(), "Security Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Add panel to window and show it
        guiFrame.add(homePanel);
        guiFrame.setVisible(true); //if it is not set visible to true 
    }

    // Main method to start the application
    public static void main(String[] args) {
        new GymGUI(); // Create and show the GUI
    }
}