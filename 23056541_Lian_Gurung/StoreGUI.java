import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class StoreGUI extends JFrame {
    // GUI Components
    private JTextField storeIdField,storeIdField2, storeNameField,storeNameField2, locationField, locationField2, openingHourField,openingHourField2, totalSalesField,totalSalesField2, totalDiscountField,totalDiscountField2,productNameField2,markedPriceField2;
    private JTextField productNameField, markedPriceField, vatInclusivePriceField;
    private JCheckBox isPaymentOnlineCheckBox, isInSalesBox;
    private JComboBox<String> purchasedYearComboBox;
    private ArrayList<Store> DepartmentList, RetailerList;

    // Panels for different interfaces
    private JPanel homePanel, addDepartmentPanel, addRetailerPanel;   

    public StoreGUI() {
        DepartmentList = new ArrayList<>();
        RetailerList = new ArrayList<>();
        
        // Setting up the GUI
        setTitle("Store Management System");
        setSize(1920, 1080); // Adjusted frame size
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new CardLayout()); // Use CardLayout for panel switching

        // Initialize panels
        homePanel = new JPanel();
        addDepartmentPanel = new JPanel();
        addRetailerPanel = new JPanel();
        
        JLabel title = new JLabel("Welcome to the System!");
        title.setFont(new Font("Arial",Font.BOLD,30));
        title.setBounds(450,150,400,200);
        
        homePanel.add(title);
        
        createHomePanel();
        createAddDepartmentPanel();
        createAddRetailerPanel();

        // Add panels to the frame
        add(homePanel, "Home");
        add(addDepartmentPanel, "AddDepartment");
        add(addRetailerPanel, "AddRetailer");

        // Show home panel initially
        showPanel("Home");

        setVisible(true);
    }

    private void createHomePanel() {
        homePanel.setLayout(null);
        homePanel.setBackground(new Color(0x77B0AA));
        
        JButton addDepartmentButton = new JButton("Department");
        JButton addRetailerButton = new JButton("Retailer");
        
        
        addDepartmentButton.setBounds(350, 320, 200, 30);
        addRetailerButton.setBounds(650, 320, 200, 30);
        
        
        // Action listeners for buttons
        addDepartmentButton.addActionListener(e -> showPanel("AddDepartment"));
        addRetailerButton.addActionListener(e -> showPanel("AddRetailer"));
        
        
        // Add buttons to panel
        homePanel.add(addDepartmentButton);
        homePanel.add(addRetailerButton);
        
    }

    private void createAddDepartmentPanel() {
        addDepartmentPanel.setLayout(null);
        addDepartmentPanel.setBackground(new Color(0x77B0AA));

        // Labels and Fields
        addLabel("Store ID:", 10, 20, addDepartmentPanel);
        addLabel("Store Name:", 10, 60, addDepartmentPanel);
        addLabel("Location:", 10, 100, addDepartmentPanel);
        addLabel("Opening Hour:", 10, 140, addDepartmentPanel);
        addLabel("Total Sales:", 10, 180, addDepartmentPanel);
        addLabel("Total Discount:", 10, 220, addDepartmentPanel);
        addLabel("Product Name:", 10, 260, addDepartmentPanel);
        addLabel("Marked Price:", 10, 300, addDepartmentPanel);
        addLabel("Is In Sales: ", 10, 340, addDepartmentPanel);
        
        // Text Fields
        storeIdField2 = addField(150, 20, addDepartmentPanel);
        storeNameField2 = addField(150, 60, addDepartmentPanel);
        locationField2 = addField(150, 100, addDepartmentPanel);
        openingHourField2 = addField(150, 140, addDepartmentPanel);
        totalSalesField2 = addField(150, 180, addDepartmentPanel);
        totalDiscountField2 = addField(150, 220, addDepartmentPanel);
        productNameField2 = addField(150, 260, addDepartmentPanel);
        markedPriceField2 = addField(150, 300, addDepartmentPanel);
        
        isInSalesBox = new JCheckBox();
        isInSalesBox.setBounds(150, 340, 20, 20);
        addDepartmentPanel.add(isInSalesBox);      
        
        JButton submitButton2 = new JButton("Add Department");
        JButton backButton2 = new JButton("Back");
        JButton clearButton2 = new JButton("Clear");
        JButton displayButton2 = new JButton("Display");
        JButton calculateDiscount = new JButton("Calculate Discount");


        submitButton2.setBounds(150, 380, 125, 30);
        backButton2.setBounds(300, 380, 100, 30);
        clearButton2.setBounds(425, 380, 100, 30);
        displayButton2.setBounds(150, 430, 100, 30);
        calculateDiscount.setBounds(150,480,150,30);
        
        // Action listeners for buttons
        submitButton2.addActionListener(e -> addDepartment());
        backButton2.addActionListener(e -> showPanel("Home"));
        clearButton2.addActionListener(e -> clearFieldsD());
        displayButton2.addActionListener(e -> displayDepartment()); // Action for display button
        calculateDiscount.addActionListener(e -> calculateDiscount());
        
        // Add buttons to panel
        addDepartmentPanel.add(submitButton2);
        addDepartmentPanel.add(backButton2);
        addDepartmentPanel.add(clearButton2);
        addDepartmentPanel.add(displayButton2);
        addDepartmentPanel.add(calculateDiscount);
    }

    private void createAddRetailerPanel() {
    addRetailerPanel.setLayout(null);
    addRetailerPanel.setBackground(new Color(0x77B0AA));

    // Labels and Fields
    addLabel("Store ID:", 10, 20, addRetailerPanel);
    addLabel("Store Name:", 10, 60, addRetailerPanel);
    addLabel("Location:", 10, 100, addRetailerPanel);
    addLabel("Opening Hour:", 10, 140, addRetailerPanel);
    addLabel("Total Sales:", 10, 180, addRetailerPanel);
    addLabel("Total Discount:", 10, 220, addRetailerPanel);
    addLabel("VAT Inclusive Price:", 10, 260, addRetailerPanel);
    addLabel("Payment Online:", 10, 300, addRetailerPanel);
    addLabel("Purchased Year:", 10, 340, addRetailerPanel);


    // Text Fields
    storeIdField = addField(150, 20, addRetailerPanel);
    storeNameField = addField(150, 60, addRetailerPanel);
    locationField = addField(150, 100, addRetailerPanel);
    openingHourField = addField(150, 140, addRetailerPanel);
    totalSalesField = addField(150, 180, addRetailerPanel);
    totalDiscountField = addField(150, 220, addRetailerPanel);
    vatInclusivePriceField = addField(150, 260, addRetailerPanel);


    // Checkbox and ComboBox
    isPaymentOnlineCheckBox = new JCheckBox("Payment Online");
    isPaymentOnlineCheckBox.setBounds(150, 300, 200, 25);
    addRetailerPanel.add(isPaymentOnlineCheckBox);

    purchasedYearComboBox = new JComboBox<>(new String[]{"2020", "2021", "2022", "2023", "2024"});
    purchasedYearComboBox.setBounds(150, 340, 200, 25);
    addRetailerPanel.add(purchasedYearComboBox);

    JButton submitButton = new JButton("Add Retailer");
    JButton backButton = new JButton("Back");
    JButton clearButton = new JButton("Clear");
    JButton displayButton = new JButton("Display");
    JButton setLoyaltyPoint = new JButton("Set Loyalty Point");
    JButton removeProduct = new JButton("Remove Product");

    submitButton.setBounds(150, 420, 125, 30);
    backButton.setBounds(295, 420, 100, 30);
    clearButton.setBounds(415, 420, 100, 30);
    displayButton.setBounds(150, 460, 100, 30);
    setLoyaltyPoint.setBounds(150, 500, 150, 30);
    removeProduct.setBounds(150, 540, 150, 30);
    // Position the display button

    // Action listeners for buttons
    submitButton.addActionListener(e -> addRetailer());
    backButton.addActionListener(e -> showPanel("Home"));
    clearButton.addActionListener(e -> clearFieldsR());
    displayButton.addActionListener(e -> displayRetailer());
    setLoyaltyPoint.addActionListener(e -> setLoyaltyPoint());// Add action for display button
    removeProduct.addActionListener(e -> removeProduct());
    
    // Add buttons to panel
    addRetailerPanel.add(submitButton);
    addRetailerPanel.add(backButton);
    addRetailerPanel.add(clearButton);
    addRetailerPanel.add(displayButton);
    addRetailerPanel.add(setLoyaltyPoint);
    addRetailerPanel.add(removeProduct);// Add display button to panel
}

    private void addLabel(String text, int x, int y, JPanel panel) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 140, 25);
        panel.add(label);
    }

    private JTextField addField(int x, int y, JPanel panel) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 200, 25);
        panel.add(field);
        return field;
    }

    private void showPanel(String panelName) {
        CardLayout cl = (CardLayout) getContentPane().getLayout();
        cl.show(getContentPane(), panelName);
    }

    

    private void addRetailer() {
    try {
        int storeId = Integer.parseInt(storeIdField.getText());
        String storeName = storeNameField.getText();
        String location = locationField.getText();
        String openingHour = openingHourField.getText();
        double totalSales = Double.parseDouble(totalSalesField.getText());
        double totalDiscount = Double.parseDouble(totalDiscountField.getText());
        int vatInclusivePrice = Integer.parseInt(vatInclusivePriceField.getText());
        boolean isPaymentOnline = isPaymentOnlineCheckBox.isSelected();
        LocalDate purchasedDate = LocalDate.of(Integer.parseInt((String) purchasedYearComboBox.getSelectedItem()), 1, 1);

        // Check if store ID already exists
        for (Store store : RetailerList) {
            if (store.getStoreID() == storeId) {
                JOptionPane.showMessageDialog(this, "Store ID already exists. Please use a different ID.");
                return;
            }
        }

        Retailer retailer = new Retailer(storeId, storeName, location, openingHour, totalSales, totalDiscount, vatInclusivePrice, isPaymentOnline, purchasedDate);
        RetailerList.add(retailer);

        JOptionPane.showMessageDialog(this, "Retailer added successfully!");

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Please enter valid numeric values.");
    } 
}

private void addDepartment() {
    try {
        int storeId = Integer.parseInt(storeIdField2.getText());
        String storeName = storeNameField2.getText();
        String location = locationField2.getText();
        String openingHour = openingHourField2.getText();
        double totalSales = Double.parseDouble(totalSalesField2.getText());
        double totalDiscount = Double.parseDouble(totalDiscountField2.getText());
        String productName = productNameField2.getText();
        double markedPrice = Double.parseDouble(markedPriceField2.getText());
        boolean isInSales = isInSalesBox.isSelected();

        // Check if Store ID already exists
        for (Store store : DepartmentList) {
            if (store.getStoreID() == storeId) {
                JOptionPane.showMessageDialog(this, "Store ID already exists. Please enter a unique Store ID.");
                return;
            }
        }

        // Create and add new Department
        Department department = new Department(storeId, storeName, location, openingHour, totalSales, totalDiscount, productName, markedPrice,isInSales);
        DepartmentList.add(department);

        JOptionPane.showMessageDialog(this, "Department added successfully!");

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Please enter valid numeric values. Error: " + ex.getMessage());
    }
}

private void displayDepartments() {
    StringBuilder displayText2 = new StringBuilder();
    boolean found = false;
    for (Store store : DepartmentList) {
        if (store instanceof Department) {
            found = true;
            Department department = (Department) store;
            displayText2.append("Department Details:\n");
            displayText2.append("Store ID: ").append(department.getStoreID()).append("\n");
            displayText2.append("Store Name: ").append(department.getStoreName()).append("\n");
            displayText2.append("Location: ").append(department.getLocation()).append("\n");
            displayText2.append("Opening Hour: ").append(department.getOpeningHour()).append("\n");
            displayText2.append("Total Sales: ").append(department.getTotalSales()).append("\n");
            displayText2.append("Total Discount: ").append(department.getTotalDiscount()).append("\n");
            displayText2.append("Product Name: ").append(department.getProductName()).append("\n");
            displayText2.append("Marked Price: ").append(department.getMarkedPrice()).append("\n");
            displayText2.append("Selling Price: ").append(department.getSellingPrice()).append("\n");
            displayText2.append("\n");
        }
    }
    
    if (!found) {
        displayText2.append("No departments found.");
    }
    
    JOptionPane.showMessageDialog(this, displayText2.toString());
}


    private void calculateDiscount() {
        String input = JOptionPane.showInputDialog(this, "Enter Store ID to calculate discount:");
        if (input == null || input.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Store ID is required.");
            return;
        }
    
        int storeId;
        try {
            storeId = Integer.parseInt(input.trim());
            } 
        catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid Store ID. Please enter a numeric value.");
        return;
            }
        boolean found=false;
        StringBuilder displayText = new StringBuilder();
        for (Store store : DepartmentList) {
            if (store.getStoreID() == storeId){
                found=true;
                if (store instanceof Department) {
                Department department = (Department) store;
                boolean isinsales = department.getIsInSales();
                department.calculateDiscountPrice(isinsales, department.getMarkedPrice());
                if(isinsales){
                    JOptionPane.showMessageDialog(this, "Discount calculated successfully!");
                }
                else
                {
                    JOptionPane.showMessageDialog(this, "Discount not calculated!");
                }
                }
        }
        }
        if (!found) {
            displayText.append("No store found with ID ").append(storeId).append(".");
            JOptionPane.showMessageDialog(this, displayText.toString());
            return;
            }
    }

    private void setLoyaltyPoint() {
        String input = JOptionPane.showInputDialog(this, "Enter Store ID to set loyaltypoint:");
        if (input == null || input.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Store ID is required.");
            return;
        }
    
        int storeId;
        try {
            storeId = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid Store ID. Please enter a numeric value.");
            return;
        }
    
        StringBuilder displayText = new StringBuilder();
        boolean found = false;
        for (Store store : RetailerList) {
            if (store.getStoreID() == storeId) {
            found = true;
            if (store instanceof Retailer) {
                Retailer retailer = (Retailer) store;
                retailer.setLoyaltyPoint();
                if(retailer.getIsPaymentOnline()){
                    JOptionPane.showMessageDialog(this, "Loyalty points set successfully!");
                }
                else
                {
                    JOptionPane.showMessageDialog(this, "Loyalty points not set!");
                }
            }
            }
            
        }
        if (!found) {
            displayText.append("No store found with ID ").append(storeId).append(".");
            JOptionPane.showMessageDialog(this, displayText.toString());
            return;
                }
    }

    private void removeProduct() {
        String input = JOptionPane.showInputDialog(this, "Enter Store ID to Remove:");
        if (input == null || input.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Store ID is required.");
            return;
        }
    
        int storeId;
        try {
            storeId = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid Store ID. Please enter a numeric value.");
            return;
        }
    
        StringBuilder displayText = new StringBuilder();
        boolean found = false;
        for (Store store : RetailerList) {
            if (store.getStoreID() == storeId) {
            found=true;
            if (store instanceof Retailer) {
                Retailer retailer = (Retailer) store;
                retailer.removeProduct();
                LocalDate oneYearAgo = LocalDate.now().minusYears(1);
                if(retailer.getLoyaltyPoint()==0 && retailer.getPurchasedDate().isBefore(oneYearAgo)){
                    JOptionPane.showMessageDialog(this, "Product removed");
                }
                else
                {
                    JOptionPane.showMessageDialog(this, "Product not removed");
                }
            }
        }
        }
        if (!found) {
            displayText.append("No store found with ID ").append(storeId).append(".");
            JOptionPane.showMessageDialog(this, displayText.toString());
            return;
                }
        
    }

private void displayDepartment() {
    String input = JOptionPane.showInputDialog(this, "Enter Store ID to Display:");
    if (input == null || input.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Store ID is required.");
        return;
    }
    
    int storeId;
    try {
        storeId = Integer.parseInt(input.trim());
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid Store ID. Please enter a numeric value.");
        return;
    }
    
    StringBuilder displayText = new StringBuilder();
    boolean found = false;
    for (Store store : DepartmentList) {
        if (store.getStoreID() == storeId) {
            found = true;
            if (store instanceof Department) {
                Department department = (Department) store;
                displayText.append("Department Details:\n");
                displayText.append("Store ID: ").append(department.getStoreID()).append("\n");
                displayText.append("Store Name: ").append(department.getStoreName()).append("\n");
                displayText.append("Location: ").append(department.getLocation()).append("\n");
                displayText.append("Opening Hour: ").append(department.getOpeningHour()).append("\n");
                displayText.append("Total Sales: ").append(department.getTotalSales()).append("\n");
                displayText.append("Total Discount: ").append(department.getTotalDiscount()).append("\n");
                displayText.append("Product Name: ").append(department.getProductName()).append("\n");
                displayText.append("Marked Price: ").append(department.getMarkedPrice()).append("\n");
                displayText.append("Selling Price: ").append(department.getSellingPrice()).append("\n");
            } 
        }
    }
    
    if (!found) {
        displayText.append("No store found with ID ").append(storeId).append(".");
    }
    
    JOptionPane.showMessageDialog(this, displayText.toString());

}

private void displayRetailer() {
    String input = JOptionPane.showInputDialog(this, "Enter Store ID to Display:");
    if (input == null || input.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Store ID is required.");
        return;
    }
    
    int storeId;
    try {
        storeId = Integer.parseInt(input.trim());
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid Store ID. Please enter a numeric value.");
        return;
    }
    
    StringBuilder displayText = new StringBuilder();
    boolean found = false;
    for (Store store : RetailerList) {
        if (store.getStoreID() == storeId) {
            found = true;
            if (store instanceof Retailer) {
                Retailer retailer = (Retailer) store;
                displayText.append("Retailer Details:\n");
                displayText.append("Store ID: ").append(retailer.getStoreID()).append("\n");
                displayText.append("Store Name: ").append(retailer.getStoreName()).append("\n");
                displayText.append("Location: ").append(retailer.getLocation()).append("\n");
                displayText.append("Opening Hour: ").append(retailer.getOpeningHour()).append("\n");
                displayText.append("Total Sales: ").append(retailer.getTotalSales()).append("\n");
                displayText.append("Total Discount: ").append(retailer.getTotalDiscount()).append("\n");
                displayText.append("VAT Inclusive Price: ").append(retailer.getVatInclusivePrice()).append("\n");
                displayText.append("Loyalty Points: ").append(retailer.getLoyaltyPoint()).append("\n");
                displayText.append("Purchased Date: ").append(retailer.getPurchasedDate()).append("\n");
            }
            displayText.append("\n");
             
        }
    }
    
    if (!found) {
        displayText.append("No store found with ID ").append(storeId).append(".");
    }
    
    JOptionPane.showMessageDialog(this, displayText.toString());

}

    private void clearFieldsD() {
        storeIdField2.setText("");
        storeNameField2.setText("");
        locationField2.setText("");
        openingHourField2.setText ("");
        totalSalesField2.setText("");
        totalDiscountField2.setText("");
        productNameField2.setText("");
        markedPriceField2.setText("");
        isInSalesBox.setSelected(false);
    }
    
    private void clearFieldsR() {
        storeIdField.setText("");
        storeNameField.setText("");
        locationField.setText("");
        openingHourField.setText ("");
        totalSalesField.setText("");
        totalDiscountField.setText("");
        isPaymentOnlineCheckBox.setSelected(false);
        vatInclusivePriceField.setText("");
        purchasedYearComboBox.setSelectedItem("2020");
    }

    public static void main(String[] args) {
        new StoreGUI();
    }
}
