import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
class Customer {
    String id, name, email, phone, purchase;
    String itemName, itemCount, amountPaid, serviceType;

    Customer(String id, String name, String email, String phone, String purchase,
             String itemName, String itemCount, String amountPaid, String serviceType) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.purchase = purchase;

        this.itemName = itemName;
        this.itemCount = itemCount;
        this.amountPaid = amountPaid;
        this.serviceType = serviceType;
    }
}
public class CRMInterface extends JFrame {
    private ArrayList<Customer> customers = new ArrayList<>();
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JTextArea displayArea;
    private JTextField idField, nameField, emailField, phoneField, purchaseField;
    private JTextField itemNameField, itemCountField, amountPaidField, serviceTypeField;
    private JTextField updateIdField;
    private JTextField uName, uEmail, uPhone, uPurchase;
    private JTextField uItemName, uItemCount, uAmountPaid, uServiceType;
    private Customer currentCustomer = null;
    public CRMInterface() {
        setTitle("📱 Smart CRM Software");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        loadDefaultCustomers();
        mainPanel.add(createStartPanel(), "Start");
        mainPanel.add(createMenuPanel(), "Menu");
        mainPanel.add(createAddPanel(), "Add");
        mainPanel.add(createViewPanel(), "View");
        mainPanel.add(createDeletePanel(), "Delete");
        mainPanel.add(createUpdatePanel(), "Update");
        add(mainPanel);
        cardLayout.show(mainPanel, "Start");
    }
    private void loadDefaultCustomers() {
        customers.add(new Customer("CUST001", "Arun Kumar", "arun@gmail.com", "9876543210",
                "Repair", "Fan Motor", "1", "850", "Service"));
        customers.add(new Customer("CUST002", "Priya", "priya@yahoo.com", "9001234567",
                "New Purchase", "Charger", "2", "600", "Install"));
        customers.add(new Customer("CUST003", "Vikram", "vikram@mail.com", "8123456789",
                "Repair", "Wiring Kit", "1", "450", "Repair"));
        customers.add(new Customer("CUST004", "Meena", "meena@gmail.com", "9876501234",
                "Replace", "Switch Box", "1", "300", "Replace"));
        customers.add(new Customer("CUST005", "Suresh", "suresh@mail.com", "8899776655",
                "New Purchase", "LED Bulb", "4", "520", "Install"));

        customers.add(new Customer("CUST006", "Lavanya", "lavanya@gmail.com", "7998877665",
                "Repair", "Stabilizer", "1", "1200", "Repair"));

        customers.add(new Customer("CUST007", "Rahul", "rahul@rediff.com", "9090909090",
                "Purchase", "Extension Box", "1", "250", "Install"));

        customers.add(new Customer("CUST008", "Geetha", "geetha@mail.com", "9556677889",
                "Repair", "Mobile Cable", "1", "150", "Replace"));

        customers.add(new Customer("CUST009", "Shiva", "shiva@gmail.com", "8112233445",
                "Purchase", "Adapter", "2", "700", "Install"));

        customers.add(new Customer("CUST010", "Anitha", "anitha@gmail.com", "7001122334",
                "Service", "TV Remote", "1", "350", "Service"));
    }

    private JPanel gradientPanel(LayoutManager layout) {
        return new JPanel(layout) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0,
                        new Color(120, 200, 255), 0, getHeight(), new Color(0, 255, 180));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
    }

    private JButton styledButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI Emoji", Font.BOLD, 18));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        return btn;
    }

    private JPanel createStartPanel() {
        JPanel panel = gradientPanel(new BorderLayout());

        JLabel title = new JLabel("🚀 CUSTOMER RELATIONSHIP MANAGEMENT 🚀", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI Emoji", Font.BOLD, 32));
        title.setForeground(Color.WHITE);

        JButton startBtn = styledButton("▶ Start", new Color(0, 170, 255));
        startBtn.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));

        panel.add(title, BorderLayout.CENTER);
        panel.add(startBtn, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createMenuPanel() {
        JPanel panel = gradientPanel(new BorderLayout());

        JLabel header = new JLabel("📋 Main Menu", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI Emoji", Font.BOLD, 30));
        header.setForeground(Color.WHITE);

        JPanel btnPanel = new JPanel(new GridLayout(5, 1, 15, 15));
        btnPanel.setOpaque(false);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(40, 250, 40, 250));

        JButton addBtn = styledButton("➕ Add Customer", Color.BLUE);
        JButton viewBtn = styledButton("👁 View Customers", Color.BLUE);
        JButton updateBtn = styledButton("✏️ Update Customer", Color.BLUE);
        JButton delBtn = styledButton("🗑 Delete Customer", Color.BLUE);
        JButton exitBtn = styledButton("🚪 Exit", Color.RED);

        addBtn.addActionListener(e -> cardLayout.show(mainPanel, "Add"));
        viewBtn.addActionListener(e -> cardLayout.show(mainPanel, "View"));
        updateBtn.addActionListener(e -> cardLayout.show(mainPanel, "Update"));
        delBtn.addActionListener(e -> cardLayout.show(mainPanel, "Delete"));
        exitBtn.addActionListener(e -> System.exit(0));

        btnPanel.add(addBtn);
        btnPanel.add(viewBtn);
        btnPanel.add(updateBtn);
        btnPanel.add(delBtn);
        btnPanel.add(exitBtn);

        panel.add(header, BorderLayout.NORTH);
        panel.add(btnPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createAddPanel() {

        JPanel panel = gradientPanel(new GridLayout(12, 2, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("➕ Add Customer Details"));

        idField = new JTextField();
        nameField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();
        purchaseField = new JTextField();

        itemNameField = new JTextField();
        itemCountField = new JTextField();
        amountPaidField = new JTextField();
        serviceTypeField = new JTextField();

        panel.add(new JLabel("🆔 ID:")); panel.add(idField);
        panel.add(new JLabel("👤 Name:")); panel.add(nameField);
        panel.add(new JLabel("📧 Email:")); panel.add(emailField);
        panel.add(new JLabel("📞 Phone:")); panel.add(phoneField);
        panel.add(new JLabel("💰 Purchase:")); panel.add(purchaseField);

        panel.add(new JLabel("📦 Item Name:")); panel.add(itemNameField);
        panel.add(new JLabel("🔢 Item Count:")); panel.add(itemCountField);
        panel.add(new JLabel("💵 Amount Paid:")); panel.add(amountPaidField);
        panel.add(new JLabel("🔄 Service Type:")); panel.add(serviceTypeField);

        JButton saveBtn = styledButton("💾 Save", Color.BLUE);
        JButton backBtn = styledButton("⬅ Back", Color.GRAY);

        saveBtn.addActionListener(e -> addCustomer());
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));

        panel.add(saveBtn);
        panel.add(backBtn);

        return panel;
    }

    private JPanel createUpdatePanel() {
        JPanel panel = gradientPanel(new GridLayout(13, 2, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("✏️ Update Customer Details"));

        updateIdField = new JTextField();
        uName = new JTextField();
        uEmail = new JTextField();
        uPhone = new JTextField();
        uPurchase = new JTextField();
        uItemName = new JTextField();
        uItemCount = new JTextField();
        uAmountPaid = new JTextField();
        uServiceType = new JTextField();

        JButton searchBtn = styledButton("🔍 Search", Color.DARK_GRAY);
        JButton saveBtn = styledButton("💾 Update", Color.BLUE);
        JButton backBtn = styledButton("⬅ Back", Color.GRAY);

        searchBtn.addActionListener(e -> searchCustomer());
        saveBtn.addActionListener(e -> updateCustomer());
        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));

        panel.add(new JLabel("Enter ID to Update:")); panel.add(updateIdField);
        panel.add(searchBtn); panel.add(new JLabel(""));

        panel.add(new JLabel("👤 Name:")); panel.add(uName);
        panel.add(new JLabel("📧 Email:")); panel.add(uEmail);
        panel.add(new JLabel("📞 Phone:")); panel.add(uPhone);
        panel.add(new JLabel("💰 Purchase:")); panel.add(uPurchase);

        panel.add(new JLabel("📦 Item Name:")); panel.add(uItemName);
        panel.add(new JLabel("🔢 Item Count:")); panel.add(uItemCount);
        panel.add(new JLabel("💵 Amount Paid:")); panel.add(uAmountPaid);
        panel.add(new JLabel("🔄 Service Type:")); panel.add(uServiceType);

        panel.add(saveBtn);
        panel.add(backBtn);

        return panel;
    }

    private void searchCustomer() {
        String id = updateIdField.getText().trim();

        for (Customer c : customers) {
            if (c.id.equals(id)) {
                currentCustomer = c;

                uName.setText(c.name);
                uEmail.setText(c.email);
                uPhone.setText(c.phone);
                uPurchase.setText(c.purchase);
                uItemName.setText(c.itemName);
                uItemCount.setText(c.itemCount);
                uAmountPaid.setText(c.amountPaid);
                uServiceType.setText(c.serviceType);

                JOptionPane.showMessageDialog(this, "✅ Record Found!");
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "❌ ID Not Found!");
    }

    private void updateCustomer() {
        if (currentCustomer == null) {
            JOptionPane.showMessageDialog(this, "⚠ Search first!");
            return;
        }

        currentCustomer.name = uName.getText();
        currentCustomer.email = uEmail.getText();
        currentCustomer.phone = uPhone.getText();
        currentCustomer.purchase = uPurchase.getText();

        currentCustomer.itemName = uItemName.getText();
        currentCustomer.itemCount = uItemCount.getText();
        currentCustomer.amountPaid = uAmountPaid.getText();
        currentCustomer.serviceType = uServiceType.getText();

        JOptionPane.showMessageDialog(this, "✅ Updated Successfully!");
    }

    private JPanel createViewPanel() {

        JPanel panel = gradientPanel(new BorderLayout());

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JButton backBtn = styledButton("⬅ Back", Color.GRAY);

        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));

        panel.add(new JScrollPane(displayArea), BorderLayout.CENTER);
        panel.add(backBtn, BorderLayout.SOUTH);

        panel.addComponentListener(new ComponentAdapter() {
            public void componentShown(ComponentEvent e) {
                viewCustomers();
            }
        });

        return panel;
    }

    private void viewCustomers() {

        displayArea.setText("");

        String header = String.format(
                "%-10s %-18s %-25s %-12s %-14s %-15s %-6s %-8s %-10s\n",
                "ID", "Name", "Email", "Phone", "Purchase",
                "Item", "Count", "Paid", "Service"
        );

        displayArea.append(header);
        displayArea.append("-------------------------------------------------------------------------------------------------------------------------------\n");

        for (Customer c : customers) {
            displayArea.append(String.format(
                    "%-10s %-18s %-25s %-12s %-14s %-15s %-6s %-8s %-10s\n",
                    c.id, c.name, c.email, c.phone, c.purchase,
                    c.itemName, c.itemCount, c.amountPaid, c.serviceType
            ));
        }
    }

    private JPanel createDeletePanel() {

        JPanel panel = gradientPanel(new FlowLayout());

        JTextField deleteField = new JTextField(15);
        JButton delBtn = styledButton("🗑 Delete", Color.RED);
        JButton backBtn = styledButton("⬅ Back", Color.GRAY);

        delBtn.addActionListener(e -> {
            String id = deleteField.getText().trim();
            boolean removed = customers.removeIf(c -> c.id.equals(id));

            JOptionPane.showMessageDialog(this,
                    removed ? "🗑 Deleted Successfully!" : "❌ ID Not Found!");
        });

        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "Menu"));

        panel.add(new JLabel("Enter ID:"));
        panel.add(deleteField);
        panel.add(delBtn);
        panel.add(backBtn);

        return panel;
    }
    private void addCustomer() {

        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String purchase = purchaseField.getText().trim();

            String itemName = itemNameField.getText().trim();
            String itemCount = itemCountField.getText().trim();
            String amountPaid = amountPaidField.getText().trim();
            String serviceType = serviceTypeField.getText().trim();

            if (id.isEmpty() || name.isEmpty() || email.isEmpty() ||
                    phone.isEmpty() || purchase.isEmpty() || itemName.isEmpty() ||
                    itemCount.isEmpty() || amountPaid.isEmpty() || serviceType.isEmpty()) {

                JOptionPane.showMessageDialog(this, "⚠ Fill ALL fields!");
                return;
            }
            if (!email.contains("@")) {
                JOptionPane.showMessageDialog(this, "❌ Invalid Email! It must contain '@'");
                return;
            }

            customers.add(new Customer(id, name, email, phone, purchase,
                    itemName, itemCount, amountPaid, serviceType));

            JOptionPane.showMessageDialog(this, "✅ Customer Added!");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Error!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CRMInterface().setVisible(true));
    }
}
