
package UI;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;


public class Cart extends javax.swing.JFrame {

    private Cashier cashierFrame;
    
    String roll;
     
    public Cart(Cashier cashier) {
        initComponents();
        this.cashierFrame = cashier;
        roll = "";
        populateCart();
        new DatabaseToTable().populateTable(Cart, this);
    }
    
    public Cart() {
        initComponents(); 
        roll="";
        populateCart();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Back = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Cart = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        ConfirmPayment = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(2, 51, 65));

        Back.setFont(new java.awt.Font("Lucida Sans", 0, 14)); // NOI18N
        Back.setForeground(new java.awt.Color(0, 0, 0));
        Back.setText("BACK");
        Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackActionPerformed(evt);
            }
        });

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Pictures/cashier (1).png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(Back)
                .addGap(299, 299, 299)
                .addComponent(jLabel3)
                .addContainerGap(542, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 109, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Back)
                .addContainerGap())
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1110, -1));

        jPanel2.setBackground(new java.awt.Color(253, 94, 2));

        Cart.setFont(new java.awt.Font("Lucida Sans", 0, 14)); // NOI18N
        Cart.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "item_id", "item_name", "quantity", "unit price", "total price"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        Cart.setRowHeight(25);
        Cart.setRowMargin(3);
        jScrollPane1.setViewportView(Cart);

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Total Amount:");

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N

        ConfirmPayment.setForeground(new java.awt.Color(0, 0, 0));
        ConfirmPayment.setText("Confirm Payment");
        ConfirmPayment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ConfirmPaymentActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1043, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(203, 203, 203)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(213, 213, 213)
                        .addComponent(ConfirmPayment)))
                .addContainerGap(37, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ConfirmPayment))
                .addContainerGap(52, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 1110, 550));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackActionPerformed
        this.setVisible(false);
    if (cashierFrame != null) {
        cashierFrame.setVisible(true);
        cashierFrame.populateInventory();
    } else {
        Cashier mm = new Cashier();
        mm.setVisible(true);
    }
    }//GEN-LAST:event_BackActionPerformed

    private void ConfirmPaymentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConfirmPaymentActionPerformed
        DefaultTableModel cartModel = (DefaultTableModel) Cart.getModel();
    Connection con = null;
    Statement stmt = null;
    ResultSet rs = null;

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection(DatabaseToTable.URL, DatabaseToTable.user, DatabaseToTable.password);

        for (int i = 0; i < cartModel.getRowCount(); i++) {
            int itemId = (int) cartModel.getValueAt(i, 0);
            int cartQuantity = Integer.parseInt(cartModel.getValueAt(i, 2).toString());
 
            String selectQuery = "SELECT quantity FROM inventory WHERE item_id = " + itemId;
            stmt = con.createStatement();
            rs = stmt.executeQuery(selectQuery);

            if (rs.next()) {
                int inventoryQuantity = rs.getInt("quantity");
                int newQuantity = inventoryQuantity - cartQuantity;

                String updateQuery = "UPDATE inventory SET quantity = " + newQuantity + " WHERE item_id = " + itemId;
                Statement updateStmt = con.createStatement();
                updateStmt.executeUpdate(updateQuery);
                updateStmt.close();

                if (newQuantity < 0) {
                    JOptionPane.showMessageDialog(this, "Insufficient stock for item ID: " + itemId, "Inventory Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } else {
                JOptionPane.showMessageDialog(this, "Item ID not found in inventory: " + itemId, "Database Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            rs.close();
            stmt.close();
        }

        String clearCartQuery = "DELETE FROM cart";
        Statement clearStmt = con.createStatement();
        clearStmt.executeUpdate(clearCartQuery);
        clearStmt.close();

        JOptionPane.showMessageDialog(this, "Payment successful! Inventory updated.", "Payment Confirmation", JOptionPane.INFORMATION_MESSAGE);
        populateCart();
        if (cashierFrame != null) {
            cashierFrame.populateInventory();
        }

    } catch (ClassNotFoundException e) {
        JOptionPane.showMessageDialog(this, "MySQL JDBC Driver not found: " + e.getMessage(), "Driver Error", JOptionPane.ERROR_MESSAGE);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Database error during payment: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
    } finally {
        try { if (rs != null) rs.close(); } catch (SQLException e) {}
        try { if (stmt != null) stmt.close(); } catch (SQLException e) {}
        try { if (con != null) con.close(); } catch (SQLException e) {}
    }
    }//GEN-LAST:event_ConfirmPaymentActionPerformed
  
    public void calculateTotal() {
        DefaultTableModel model = (DefaultTableModel) Cart.getModel();
        double total = 0.0;
        for (int i = 0; i < model.getRowCount(); i++) {
        Object value = model.getValueAt(i, 4);
        if (value != null) {
            try {
                double price = Double.parseDouble(value.toString());
                total += price;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Error parsing total price at row" + i + ": " + value + " - " +e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    String formattedTotal = String.format("%.2f", total);
    jLabel2.setText(formattedTotal);
    
}
    
    public void populateCart() {
        new DatabaseToTable().populateTable(Cart, this);
        TableRowSorter<TableModel> sorter = new TableRowSorter<>(Cart.getModel());
        Cart.setRowSorter(sorter);
        calculateTotal();
    }

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Cart().setVisible(true);
            }
        });
    }

    public class DatabaseToTable {

        private static final String URL = "jdbc:mysql://localhost:3306/inkei?serverTimezone=Asia/Kuala_Lumpur";
        private static final String user = "root";
        private static final String password = "root";

        public void populateTable(JTable table, java.awt.Component parent) {
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0);
            Connection con = null;
            Statement stmt = null;
            ResultSet rs = null;

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection(URL, user, password);

                String query = "SELECT item_id, item_name, quantity, price, totprice FROM cart";
                stmt = con.createStatement();
                rs = stmt.executeQuery(query);

                while (rs.next()) {
                    Object[] row = {
                        rs.getInt("item_id"),
                        rs.getString("item_name"),
                        rs.getInt("quantity"),
                        rs.getFloat("price"),
                        rs.getString("totprice")
                    };
                    model.addRow(row);
                }
            } catch (ClassNotFoundException e) {
                JOptionPane.showMessageDialog(parent, "MySQL JDBC Driver not found: " + e.getMessage());
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(parent, "Error accessing the database: " + e.getMessage());
            } finally {

                try { if (rs != null) rs.close(); } catch (SQLException e) {}
                try { if (stmt != null) stmt.close(); } catch (SQLException e) {}
                try { if (con != null) con.close(); } catch (SQLException e) {}
            }
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Back;
    private javax.swing.JTable Cart;
    private javax.swing.JButton ConfirmPayment;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
