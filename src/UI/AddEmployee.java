
package UI;

import static JDBC.jdbcConnection.getConnection;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.Date;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Calendar;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class AddEmployee extends javax.swing.JFrame {

 
    private Employee parentFrame;

    public void setParentFrame(Employee parent) {
        this.parentFrame = parent;
    }
    
    public AddEmployee() {
        initComponents();
        setDateChooserConstraints();
    }
    
     private void setDateChooserConstraints() {

        Calendar maxDate1 = Calendar.getInstance();
        maxDate1.set(2015, Calendar.DECEMBER, 31);
        Birthday.setMaxSelectableDate(maxDate1.getTime());

        Calendar initialDate1 = Calendar.getInstance();
        initialDate1.set(2015, Calendar.DECEMBER, 31);
        Birthday.setDate(initialDate1.getTime());

        Birthday.addPropertyChangeListener("date", new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent evt) {
                if ("date".equals(evt.getPropertyName())) {
                    Date selectedDate = Birthday.getDate();
                    Calendar selectedCalendar = Calendar.getInstance();
                    if (selectedDate != null) {
                        selectedCalendar.setTime(selectedDate);
                        if (selectedCalendar.get(Calendar.YEAR) > 2015) {
                            JOptionPane.showMessageDialog(AddEmployee.this, "Please select a date in 2015 or earlier for Birthday.", "Date Selection Error", JOptionPane.WARNING_MESSAGE);
                            Birthday.setDate(maxDate1.getTime());
                        }
                    }
                }
            }
        });

        FirstDay.setMaxSelectableDate(new Date());

        FirstDay.addPropertyChangeListener("date", new PropertyChangeListener() {
            @Override
            public void propertyChange(PropertyChangeEvent evt) {
                if ("date".equals(evt.getPropertyName())) {
                    Date selectedDate = FirstDay.getDate();
                    Date today = new Date();
                    if (selectedDate != null && selectedDate.after(today)) {
                         JOptionPane.showMessageDialog(AddEmployee.this, "The first day cannot be in the future.", "Date Selection Error", JOptionPane.WARNING_MESSAGE);
                         FirstDay.setDate(today);
                    }
                }
            }
        });
   }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        FirstName = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        MiddleName = new javax.swing.JTextField();
        LastName = new javax.swing.JTextField();
        Extension = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        Birthday = new com.toedter.calendar.JDateChooser();
        jLabel5 = new javax.swing.JLabel();
        Male = new javax.swing.JRadioButton();
        Female = new javax.swing.JRadioButton();
        jLabel6 = new javax.swing.JLabel();
        Position = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        Rate = new javax.swing.JTextField();
        FirstDay = new com.toedter.calendar.JDateChooser();
        jLabel8 = new javax.swing.JLabel();
        addEmployee = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(79, 93, 117));

        jLabel1.setText("First Name");

        jLabel2.setText("Middle Name");

        jLabel3.setText("Last Name");

        jLabel4.setText("Extension");

        jLabel5.setText("Birthday");

        buttonGroup1.add(Male);
        Male.setText("Male");

        buttonGroup1.add(Female);
        Female.setText("Female");

        jLabel6.setText("Position");

        Position.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Cashier", "Bag Boy", "Sales Person", "BOSS" }));
        Position.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PositionActionPerformed(evt);
            }
        });

        jLabel7.setText("Rate");

        Rate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RateActionPerformed(evt);
            }
        });
        Rate.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                RateKeyTyped(evt);
            }
        });

        jLabel8.setText("1st day");

        addEmployee.setText("Add Employee");
        addEmployee.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addEmployeeActionPerformed(evt);
            }
        });

        jLabel9.setText("must be 2015 and below");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(FirstName, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(MiddleName, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(LastName, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(Extension, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(addEmployee)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel9))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(Birthday, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addGap(91, 91, 91)
                                .addComponent(jLabel8)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Male)
                        .addGap(18, 18, 18)
                        .addComponent(Female)
                        .addGap(53, 53, 53)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(Position, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(Rate, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(FirstDay, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(24, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(FirstName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(MiddleName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LastName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Extension, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(jLabel9))
                        .addGap(15, 15, 15)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Male)
                            .addComponent(Female)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Position, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(49, 49, 49)
                        .addComponent(Birthday, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addGap(13, 13, 13)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Rate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(FirstDay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(3, 3, 3)
                .addComponent(addEmployee)
                .addGap(219, 219, 219))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 290));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void PositionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PositionActionPerformed
       
    }//GEN-LAST:event_PositionActionPerformed

    private void addEmployeeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addEmployeeActionPerformed
        String firstName = FirstName.getText().trim();
        String middleName = MiddleName.getText().trim();
        String lastName = LastName.getText().trim();
        String extension = Extension.getText().trim();
        Date birthday = Birthday.getDate();
        String gender = "";
        if (Male.isSelected()) {
            gender = "Male";
        } else if (Female.isSelected()) {
            gender = "Female";
        }
        Object position = Position.getSelectedItem();
        String rate = Rate.getText().trim();
        Date firstDay = FirstDay.getDate();

        StringBuilder missingFields = new StringBuilder("Please fill in the following missing fields:\n");
        boolean isMissing = false;

        if (firstName.isEmpty()) {
            missingFields.append("- First Name\n");
            isMissing = true;
        }
        if (middleName.isEmpty()) {
            missingFields.append("- Middle Name\n");
            isMissing = true;
        }
        if (lastName.isEmpty()) {
            missingFields.append("- Last Name\n");
            isMissing = true;
        }
        if (extension.isEmpty()) {
            missingFields.append("- Extension Name\n");
            isMissing = true;
        }
        if (birthday == null) {
            missingFields.append("- Birthday\n");
            isMissing = true;
        }
        if (gender.isEmpty()) {
            missingFields.append("- Gender\n");
            isMissing = true;
        }
        if (position == null) {
            missingFields.append("- Position\n");
            isMissing = true;
        }
        if (rate.isEmpty()) {
            missingFields.append("- Rate\n");
            isMissing = true;
        }
        if (firstDay == null) {
            missingFields.append("- 1st Day\n");
            isMissing = true;
        }

        if (isMissing) {
            JOptionPane.showMessageDialog(this, missingFields.toString(), "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Todatabase(firstName, middleName, lastName, extension, birthday, gender, position, rate, firstDay);

        if (parentFrame != null) {
            parentFrame.populateEmployeeTable();
        }
        this.dispose();
    }//GEN-LAST:event_addEmployeeActionPerformed

    private void RateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RateActionPerformed
       
    }//GEN-LAST:event_RateActionPerformed

    private void RateKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_RateKeyTyped
        char c = evt.getKeyChar();
        String currentText = Rate.getText();
        int decimalPointCount = 0;

        for (int i = 0; i < currentText.length(); i++) {
            if (currentText.charAt(i) == '.') {
                decimalPointCount++;
            }
        }

        if (!Character.isDigit(c) && c != '.') {
            evt.consume();
        } else if (c == '.' && decimalPointCount >= 1) {
            evt.consume();
            JOptionPane.showMessageDialog(this, "You cannot enter more than one decimal point.", "Input Error", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_RateKeyTyped

  
    public static void main(String args[]) {
      
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AddEmployee().setVisible(true);
            }
        });
    }
    
    public void Todatabase (String Firstname, String Middlename, String Lastname, String Extension, Date Bdate, String Gender
            ,Object Position, String Rate, Date Firstday){
        Connection conn = null;
        PreparedStatement psCheck = null;
        ResultSet rsCheck = null;
        PreparedStatement psInsert = null;

        try {
            conn = getConnection();

            String checkSql = "SELECT COUNT(*) FROM employees WHERE FirstName = ? AND MiddleName = ? AND LastName = ?";
            psCheck = conn.prepareStatement(checkSql);
            psCheck.setString(1, Firstname);
            psCheck.setString(2, Middlename);
            psCheck.setString(3, Lastname);
            rsCheck = psCheck.executeQuery();
            rsCheck.next();
            int count = rsCheck.getInt(1);

            if (count > 0) {
                JOptionPane.showMessageDialog(this, "An employee with this First, Middle, and Last name already exists.", "Duplicate Entry", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String sqlSave = "INSERT INTO employees(FirstName, MiddleName, LastName, Extension, Birthday, Gender, Position, Rate, FirstDay) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";
            psInsert = conn.prepareStatement(sqlSave);
            psInsert.setString(1, Firstname);
            psInsert.setString(2, Middlename);
            psInsert.setString(3, Lastname);
            psInsert.setString(4, Extension);
            psInsert.setDate(5, new java.sql.Date(Bdate.getTime()));
            psInsert.setString(6, Gender);
            psInsert.setObject(7, Position);
            psInsert.setString(8, Rate);
            psInsert.setDate(9, new java.sql.Date(Firstday.getTime()));

            if (psInsert.executeUpdate() > 0){
                JOptionPane.showMessageDialog(this, "Employee is successfully added.");
            } else {
                JOptionPane.showMessageDialog(this, "Employee failed to register.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,e); 
        } finally {
            try { if (rsCheck != null) rsCheck.close(); } catch (SQLException e) {}
            try { if (psCheck != null) psCheck.close(); } catch (SQLException e) {}
            try { if (psInsert != null) psInsert.close(); } catch (SQLException e) {}
            try { if (conn != null) conn.close(); } catch (SQLException e) {}
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.toedter.calendar.JDateChooser Birthday;
    private javax.swing.JTextField Extension;
    private javax.swing.JRadioButton Female;
    private com.toedter.calendar.JDateChooser FirstDay;
    private javax.swing.JTextField FirstName;
    private javax.swing.JTextField LastName;
    private javax.swing.JRadioButton Male;
    private javax.swing.JTextField MiddleName;
    private javax.swing.JComboBox<String> Position;
    private javax.swing.JTextField Rate;
    private javax.swing.JButton addEmployee;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
