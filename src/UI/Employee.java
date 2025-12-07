
package UI;


import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.sql.PreparedStatement;
import javax.swing.RowFilter;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;


public class Employee extends javax.swing.JFrame {

    public Employee() {
        initComponents();
        populateEmployeeTable();
    }

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        EmployeeTable = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jTextField1 = new javax.swing.JTextField();
        Search = new javax.swing.JButton();
        AddEmployee = new javax.swing.JButton();
        EmployeeInformation = new javax.swing.JButton();
        Delete = new javax.swing.JButton();
        Logout = new javax.swing.JButton();
        Back = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        EmployeeTable.setFont(new java.awt.Font("Lucida Sans", 0, 14)); // NOI18N
        EmployeeTable.setForeground(new java.awt.Color(0, 0, 0));
        EmployeeTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "employee ID", "Name", "Gender", "Birthday", "Position", "Salary Rate", "1st Day Duty"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(EmployeeTable);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(213, 0, 920, 676));

        jPanel1.setBackground(new java.awt.Color(2, 51, 65));

        jComboBox1.setFont(new java.awt.Font("Lucida Sans", 0, 14)); // NOI18N
        jComboBox1.setForeground(new java.awt.Color(0, 0, 0));
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Last Name", "First Name" }));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Pictures/resize.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addContainerGap(991, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1120, 100));

        jPanel2.setBackground(new java.awt.Color(253, 94, 2));

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });

        Search.setFont(new java.awt.Font("Lucida Sans", 0, 14)); // NOI18N
        Search.setForeground(new java.awt.Color(0, 0, 0));
        Search.setText("Search");
        Search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SearchActionPerformed(evt);
            }
        });

        AddEmployee.setFont(new java.awt.Font("Lucida Sans", 0, 14)); // NOI18N
        AddEmployee.setForeground(new java.awt.Color(0, 0, 0));
        AddEmployee.setText("Add Employee");
        AddEmployee.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddEmployeeActionPerformed(evt);
            }
        });

        EmployeeInformation.setFont(new java.awt.Font("Lucida Sans", 0, 14)); // NOI18N
        EmployeeInformation.setForeground(new java.awt.Color(0, 0, 0));
        EmployeeInformation.setText("Employee Information");
        EmployeeInformation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EmployeeInformationActionPerformed(evt);
            }
        });

        Delete.setFont(new java.awt.Font("Lucida Sans", 0, 14)); // NOI18N
        Delete.setForeground(new java.awt.Color(0, 0, 0));
        Delete.setText("Delete");
        Delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteActionPerformed(evt);
            }
        });

        Logout.setFont(new java.awt.Font("Lucida Sans", 0, 14)); // NOI18N
        Logout.setForeground(new java.awt.Color(0, 0, 0));
        Logout.setText("Logout");
        Logout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LogoutActionPerformed(evt);
            }
        });

        Back.setFont(new java.awt.Font("Lucida Sans", 0, 14)); // NOI18N
        Back.setForeground(new java.awt.Color(0, 0, 0));
        Back.setText("Back");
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
                .addGap(14, 14, 14)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(EmployeeInformation, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Search, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(AddEmployee, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jTextField1)
                    .addComponent(Delete, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Back, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Logout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(916, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Search)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(AddEmployee)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(EmployeeInformation)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Delete)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Back)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Logout)
                .addContainerGap(372, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 1120, 580));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void AddEmployeeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddEmployeeActionPerformed
        AddEmployee ae = new AddEmployee();
        ae.setParentFrame(this);
        ae.setVisible(true);
    }//GEN-LAST:event_AddEmployeeActionPerformed

    private void EmployeeInformationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EmployeeInformationActionPerformed
      int selectedRow = EmployeeTable.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select an employee to view/edit.");
        return;
    }

    DefaultTableModel model = (DefaultTableModel) EmployeeTable.getModel();

    int employeeId = (Integer) model.getValueAt(selectedRow, 0);
    
    String fullNameWithExtension = (String) model.getValueAt(selectedRow, 1);
    String gender = (String) model.getValueAt(selectedRow, 2);
    java.util.Date birthday = (java.util.Date) model.getValueAt(selectedRow, 3);
    Object position = model.getValueAt(selectedRow, 4);
    Double rate = (Double) model.getValueAt(selectedRow, 5);
    java.util.Date firstDayDuty = (java.util.Date) model.getValueAt(selectedRow, 6);

    String firstName = "";
    String middleName = "";
    String lastName = "";
    String extension = "";

    String[] nameParts = fullNameWithExtension.split(",");

    if (nameParts.length > 0) {
        lastName = nameParts[0].trim();

        if (nameParts.length > 1) {
            String remainingName = nameParts[1].trim();
            String[] firstAndMiddle = remainingName.split(" ");

            if (firstAndMiddle.length > 0) {
                StringBuilder firstNameBuilder = new StringBuilder();
                if (firstAndMiddle.length > 1) {
                   
                    for (int i = 0; i < firstAndMiddle.length - 1; i++) {
                        firstNameBuilder.append(firstAndMiddle[i]).append(" ");
                    }
                    firstName = firstNameBuilder.toString().trim();
                   
                    middleName = firstAndMiddle[firstAndMiddle.length - 1].trim();
                } else {
                    firstName = firstAndMiddle[0].trim();
                }
            }
        }
    }
    extension = getExtensionFromDatabase(employeeId);

    EmployeeInformation ei = new EmployeeInformation();

    ei.populateFields(firstName, middleName, lastName, extension, gender, birthday, position, rate, firstDayDuty, employeeId);
  
    ei.setEmployeeFrame(this);
    ei.setVisible(true);   
    
    }//GEN-LAST:event_EmployeeInformationActionPerformed

    private void DeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteActionPerformed
 
   int selectedRow = EmployeeTable.getSelectedRow();

    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select an employee to delete.");
        return;
    }

    int employeeIdToDelete = getEmployeeIdFromSelectedRow();

    if (employeeIdToDelete == -1) {
        JOptionPane.showMessageDialog(this, "Could not retrieve employee ID for deletion.");
        return;
    }

    int confirmation = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete employee ID: " 
                        + employeeIdToDelete + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);

    if (confirmation == JOptionPane.YES_OPTION) {
        String URL = "jdbc:mysql://localhost:3306/inkei?serverTimezone=Asia/Kuala_Lumpur";
        String user = "root";
        String password = "root";
        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, user, password);
            String query = "DELETE FROM employees WHERE idemployees = ?";
            pstmt = con.prepareStatement(query);
            pstmt.setInt(1, employeeIdToDelete);

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                JOptionPane.showMessageDialog(this, "Employee deleted successfully.");
                populateEmployeeTable();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete employee.");
            }

        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(this, "MySQL JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error deleting employee: " + e.getMessage());
        } finally {
            try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
            try { if (con != null) con.close(); } catch (SQLException e) {}
        }
      }
    }//GEN-LAST:event_DeleteActionPerformed

    private void SearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchActionPerformed
        performSearch();
    }//GEN-LAST:event_SearchActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        performSearch();
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackActionPerformed
        Body b = new Body();
        b.setVisible(true);
        dispose();
    }//GEN-LAST:event_BackActionPerformed

    private void LogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogoutActionPerformed
            int choice = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to log out?",
            "Confirm Exit",
            JOptionPane.YES_NO_OPTION);

    if (choice == JOptionPane.YES_OPTION) {
        System.exit(0);
        JOptionPane.showMessageDialog(this, "Logout Cancelled.");
    }
    }//GEN-LAST:event_LogoutActionPerformed

    private void performSearch() {
        String searchText = jTextField1.getText().trim();
        TableRowSorter<TableModel> sorter = (TableRowSorter<TableModel>) EmployeeTable.getRowSorter();
        String selectedCriteria = (String) jComboBox1.getSelectedItem();
        int columnIndexToFilter = -1;

    if (sorter != null) {
        if (searchText.isEmpty()) {
            sorter.setRowFilter(null);
            return;
        }

        if ("Last Name".equals(selectedCriteria)) {
            columnIndexToFilter = 1;
            RowFilter<TableModel, Integer> rf = RowFilter.regexFilter("(?i)^" + searchText, columnIndexToFilter);
            sorter.setRowFilter(rf);
        } else if ("First Name".equals(selectedCriteria)) {
            columnIndexToFilter = 1;
            RowFilter<TableModel, Integer> rf = RowFilter.regexFilter("(?i).*,\\s+" + searchText, columnIndexToFilter);
            sorter.setRowFilter(rf);
        } else {
            
            RowFilter<TableModel, Integer> rf = RowFilter.regexFilter("(?i)" + searchText, 1);
            sorter.setRowFilter(rf);
        }
    }
}
    
    public void populateEmployeeTable() {
        DatabaseToTable.populateTable(EmployeeTable);
        
        TableRowSorter<TableModel> sorter = new TableRowSorter<>(EmployeeTable.getModel());
        EmployeeTable.setRowSorter(sorter);  
}
    
    private int getEmployeeIdFromSelectedRow() {
        int selectedRow = EmployeeTable.getSelectedRow();
        if (selectedRow != -1 && EmployeeTable.getColumnCount() > 0) {
        Object idObject = EmployeeTable.getValueAt(selectedRow, 0);
        if (idObject instanceof Number) {
            return ((Number) idObject).intValue();
        }
    }
    return -1;
}

    private String getExtensionFromDatabase(int employeeId) {
    String extension = "";
    String URL = "jdbc:mysql://localhost:3306/inkei?serverTimezone=Asia/Kuala_Lumpur";
    String user = "root";
    String password = "root";
    Connection con = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con = DriverManager.getConnection(URL, user, password);
        String query = "SELECT Extension FROM employees WHERE idemployees = ?";
        pstmt = con.prepareStatement(query);
        pstmt.setInt(1, employeeId);
        rs = pstmt.executeQuery();
        if (rs.next()) {
            extension = rs.getString("Extension");
        }
    } catch (ClassNotFoundException e) {
        JOptionPane.showMessageDialog(this, "MySQL JDBC Driver not found: " + e.getMessage());
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error accessing the database: " + e.getMessage());
    } finally {
        try { if (rs != null) rs.close(); } catch (SQLException e) {}
        try { if (pstmt != null) pstmt.close(); } catch (SQLException e) {}
        try { if (con != null) con.close(); } catch (SQLException e) {}
    }
    return extension;
}
    
    public static void main(String args[]) {
    
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Employee().setVisible(true);
            }
        });
    }
    
    public class DatabaseToTable {

    private static final String URL = "jdbc:mysql://localhost:3306/inkei?serverTimezone=Asia/Kuala_Lumpur";
    private static final String user = "root";
    private static final String password = "root";

    public static void populateTable(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0);
            Login sf = new Login();
            Connection con = null;
            Statement stmt = null;
            ResultSet rs = null;

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection(URL, user, password);

                String query = "SELECT idemployees, FirstName, MiddleName,LastName, Extension, Birthday, Gender, Position, Rate, FirstDay FROM employees";
                stmt = con.createStatement();
                rs = stmt.executeQuery(query);

                while (rs.next()) {
                    int employeeId = rs.getInt("idemployees");
                    String firstName = rs.getString("FirstName");
                    String middleName = rs.getString("MiddleName");
                    String lastName = rs.getString("LastName");
                    String extension = rs.getString("Extension");

                    String fullName = lastName;
                    if (firstName != null && !firstName.trim().isEmpty()) {
                        fullName += ", " + firstName ;
                    }
                    fullName += " " + middleName;
                    if (extension != null && !extension.trim().isEmpty()) {
                        fullName += " ";
                    }

                    Object[] row = {
                            employeeId,
                            fullName,
                            rs.getString("Gender"), 
                            rs.getDate("Birthday"),
                            rs.getObject("Position"),
                            rs.getDouble("Rate"),
                            rs.getDate("FirstDay")
                            
                    };
                    model.addRow(row);
                }
               
            } catch (ClassNotFoundException e) {
                JOptionPane.showMessageDialog(sf, "MySQL JDBC Driver not found: " + e.getMessage());
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(sf, "Error accessing the database: " + e.getMessage());
            } finally {
                
                try { if (rs != null) rs.close(); } catch (SQLException e) {}
                try { if (stmt != null) stmt.close(); } catch (SQLException e) {}
                try { if (con != null) con.close(); } catch (SQLException e) {}
            }
            
        }
 
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddEmployee;
    private javax.swing.JButton Back;
    private javax.swing.JButton Delete;
    private javax.swing.JButton EmployeeInformation;
    private javax.swing.JTable EmployeeTable;
    private javax.swing.JButton Logout;
    private javax.swing.JButton Search;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
