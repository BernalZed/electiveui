
package UI;

import static JDBC.jdbcConnection.getConnection;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.sql.SQLException;


public class Addproduct extends javax.swing.JFrame {

   
    public Addproduct() {
        initComponents();
        setDateChooserListeners();
    }
    
     private void setDateChooserListeners() {
        MFD.addPropertyChangeListener("date", new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent evt) {
                if ("date".equals(evt.getPropertyName())) {
                    Date mfdDate = MFD.getDate();
                    Date expDate = EXP.getDate();
                    if (mfdDate != null && expDate != null && mfdDate.after(expDate)) {
                        JOptionPane.showMessageDialog(Addproduct.this, "MFD must be before EXP.", "Date Error", JOptionPane.WARNING_MESSAGE);
                        MFD.setDate(expDate);
                    }
                }
            }
        });

        EXP.addPropertyChangeListener("date", new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent evt) {
                if ("date".equals(evt.getPropertyName())) {
                    Date mfdDate = MFD.getDate();
                    Date expDate = EXP.getDate();
                    if (mfdDate != null && expDate != null && mfdDate.after(expDate)) {
                        JOptionPane.showMessageDialog(Addproduct.this, "EXP must be after MFD.", "Date Error", JOptionPane.WARNING_MESSAGE);
                        EXP.setDate(mfdDate);
                    }
                }
            }
        });
    }
    
    public void clearfields (){
        item_id.setText("");
        item_name.setText("");
        quantity.setText("");
        ppu.setText("");
        MFD.setDate(null);
        EXP.setDate(null);
        batch.setText("");
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        item_id = new javax.swing.JTextField();
        item_name = new javax.swing.JTextField();
        quantity = new javax.swing.JTextField();
        ppu = new javax.swing.JTextField();
        MFD = new com.toedter.calendar.JDateChooser();
        EXP = new com.toedter.calendar.JDateChooser();
        batch = new javax.swing.JTextField();
        AddProduct = new javax.swing.JButton();
        Back = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(2, 51, 65));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(252, 245, 227));
        jLabel3.setText("ADD PRODUCT");

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Pictures/Addproduct.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(71, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 430, -1));

        jPanel2.setBackground(new java.awt.Color(253, 94, 2));
        jPanel2.setForeground(new java.awt.Color(0, 0, 0));

        jLabel4.setFont(new java.awt.Font("Lucida Sans", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Item Id:");

        jLabel5.setFont(new java.awt.Font("Lucida Sans", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Item Name:");

        jLabel6.setFont(new java.awt.Font("Lucida Sans", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Quantity:");

        jLabel7.setFont(new java.awt.Font("Lucida Sans", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Price / Unit:");

        jLabel9.setFont(new java.awt.Font("Lucida Sans", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("MFD:");

        jLabel8.setFont(new java.awt.Font("Lucida Sans", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("EXP:");

        jLabel10.setFont(new java.awt.Font("Lucida Sans", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("Batchno:");

        item_id.setBackground(new java.awt.Color(252, 245, 227));
        item_id.setForeground(new java.awt.Color(0, 0, 0));

        item_name.setBackground(new java.awt.Color(252, 245, 227));
        item_name.setForeground(new java.awt.Color(0, 0, 0));

        quantity.setBackground(new java.awt.Color(252, 245, 227));
        quantity.setForeground(new java.awt.Color(0, 0, 0));

        ppu.setBackground(new java.awt.Color(252, 245, 227));
        ppu.setForeground(new java.awt.Color(0, 0, 0));

        MFD.setBackground(new java.awt.Color(252, 245, 227));
        MFD.setForeground(new java.awt.Color(2, 51, 65));

        EXP.setBackground(new java.awt.Color(252, 245, 227));
        EXP.setForeground(new java.awt.Color(2, 51, 65));

        batch.setBackground(new java.awt.Color(252, 245, 227));
        batch.setForeground(new java.awt.Color(0, 0, 0));

        AddProduct.setBackground(new java.awt.Color(252, 245, 227));
        AddProduct.setFont(new java.awt.Font("Lucida Sans", 1, 14)); // NOI18N
        AddProduct.setForeground(new java.awt.Color(2, 51, 65));
        AddProduct.setText("ADD");
        AddProduct.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddProductActionPerformed(evt);
            }
        });

        Back.setBackground(new java.awt.Color(252, 245, 227));
        Back.setFont(new java.awt.Font("Lucida Sans", 1, 14)); // NOI18N
        Back.setForeground(new java.awt.Color(2, 51, 65));
        Back.setText("BACK");
        Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)))
                    .addComponent(jLabel7)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addGap(6, 6, 6)
                            .addComponent(jLabel8))
                        .addComponent(jLabel9))
                    .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(Back, javax.swing.GroupLayout.DEFAULT_SIZE, 218, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(AddProduct, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(item_id, javax.swing.GroupLayout.DEFAULT_SIZE, 218, Short.MAX_VALUE)
                        .addComponent(item_name)
                        .addComponent(quantity)
                        .addComponent(ppu)
                        .addComponent(MFD, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(EXP, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(batch, javax.swing.GroupLayout.Alignment.TRAILING)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(item_id, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(5, 5, 5)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(item_name, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel5))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel6)
                                    .addComponent(quantity, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7)
                                    .addComponent(ppu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(MFD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel9))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(EXP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(batch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(AddProduct)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Back)
                .addContainerGap(31, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 430, 330));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void AddProductActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddProductActionPerformed
    java.util.Date selectedDate = MFD.getDate();
    java.util.Date selectedDate1 = EXP.getDate();
       LocalDateTime setTimeStamp = LocalDateTime.now();       
       saveProduct(item_id.getText(),item_name.getText(),
               quantity.getText(),ppu.getText(),
               selectedDate, selectedDate1, batch.getText(), Timestamp.valueOf(setTimeStamp));
       clearfields();
    }//GEN-LAST:event_AddProductActionPerformed

    private void BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackActionPerformed
        Stocks mm = new Stocks();
        mm.setVisible(true);
        dispose();
    }//GEN-LAST:event_BackActionPerformed
 
    public static void main(String args[]) {
     
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Addproduct().setVisible(true);
            }
        });
    }
    
        public void saveProduct(String itemId, String itemName, String quantity, String price, Date mfd, Date exp, String batch, Timestamp timeStamp) {
        Connection conn = null;
        PreparedStatement psInsert = null;
        PreparedStatement psCheck = null;
        ResultSet rs = null;
        boolean isDuplicate = false;
        String duplicateField = "";

        try {
            conn = getConnection();

            String checkSql = "SELECT COUNT(*) FROM inventory WHERE item_id = ? OR item_name = ? OR batch = ?";
            psCheck = conn.prepareStatement(checkSql);
            psCheck.setString(1, itemId);
            psCheck.setString(2, itemName);
            psCheck.setString(3, batch);
            rs = psCheck.executeQuery();
            rs.next();
            int count = rs.getInt(1);

            if (count > 0) {
 
                String checkIdSql = "SELECT COUNT(*) FROM inventory WHERE item_id = ?";
                PreparedStatement psCheckId = conn.prepareStatement(checkIdSql);
                psCheckId.setString(1, itemId);
                ResultSet rsId = psCheckId.executeQuery();
                rsId.next();
                if (rsId.getInt(1) > 0) {
                    duplicateField = "Item ID";
                } else {
                    String checkNameSql = "SELECT COUNT(*) FROM inventory WHERE item_name = ?";
                    PreparedStatement psCheckName = conn.prepareStatement(checkNameSql);
                    psCheckName.setString(1, itemName);
                    ResultSet rsName = psCheckName.executeQuery();
                    rsName.next();
                    if (rsName.getInt(1) > 0) {
                        duplicateField = "Item Name";
                    } else {
                        String checkBatchSql = "SELECT COUNT(*) FROM inventory WHERE batch = ?";
                        PreparedStatement psCheckBatch = conn.prepareStatement(checkBatchSql);
                        psCheckBatch.setString(1, batch);
                        ResultSet rsBatch = psCheckBatch.executeQuery();
                        rsBatch.next();
                        if (rsBatch.getInt(1) > 0) {
                            duplicateField = "Batch Number";
                        }
                    }
                    rsName.close();
                    psCheckName.close();
                }
                rsId.close();
                psCheckId.close();

                JOptionPane.showMessageDialog(this, "Product with this " + duplicateField + " already exists.", "Duplicate Entry", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String sqlSave = "INSERT INTO inventory(item_id, item_name, quantity, Price, Mfd, Exp, batch, timeStamp) VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
            psInsert = conn.prepareStatement(sqlSave);
            psInsert.setString(1, itemId);
            psInsert.setString(2, itemName);
            psInsert.setString(3, quantity);
            psInsert.setObject(4, price);
            psInsert.setDate(5, new java.sql.Date(mfd.getTime()));
            psInsert.setDate(6, new java.sql.Date(exp.getTime()));
            psInsert.setString(7, batch);
            psInsert.setTimestamp(8, timeStamp);

            if (psInsert.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(this, "Product successfully Added.");
            } else {
                JOptionPane.showMessageDialog(this, "Product failed to Add.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            try {
                if (rs != null) rs.close();
                if (psCheck != null) psCheck.close();
                if (psInsert != null) psInsert.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error closing connections: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddProduct;
    private javax.swing.JButton Back;
    private com.toedter.calendar.JDateChooser EXP;
    private com.toedter.calendar.JDateChooser MFD;
    private javax.swing.JTextField batch;
    private javax.swing.JTextField item_id;
    private javax.swing.JTextField item_name;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField ppu;
    private javax.swing.JTextField quantity;
    // End of variables declaration//GEN-END:variables
}
