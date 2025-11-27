package View.Master;

import com.mysql.cj.protocol.Resultset;
import Config.Database;
import View.FormLogin;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public final class MenuPergantianPassword extends javax.swing.JPanel {
  
    private final Connection conn;
    private FormLogin formLogin;
    
    
    
    public MenuPergantianPassword() {
       initComponents();
       
       conn = Database.getConnection();
       formLogin = new FormLogin();
       actionButton();
      
    
    }
        
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        rbKelamin = new javax.swing.ButtonGroup();
        panelMain = new javax.swing.JPanel();
        panelAdd = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        lbPassword = new javax.swing.JLabel();
        btnSave = new Castom.JButtonCustom();
        btnCancel = new Castom.JButtonCustom();
        txtUsername = new Castom.JtextCustom();
        txtPassLama = new Castom.JpasswordCustom();
        lbPassword1 = new javax.swing.JLabel();
        txtPassBaru = new Castom.JpasswordCustom();
        lbPassword2 = new javax.swing.JLabel();
        txtKonfirmPassBaru = new Castom.JpasswordCustom();

        setLayout(new java.awt.CardLayout());

        panelMain.setBackground(new java.awt.Color(255, 255, 255));
        panelMain.setPreferredSize(new java.awt.Dimension(1784, 889));
        panelMain.setLayout(new java.awt.CardLayout());

        panelAdd.setBackground(new java.awt.Color(255, 255, 255));
        panelAdd.setPreferredSize(new java.awt.Dimension(1784, 889));

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("Pergantian Password");

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 102, 102));
        jLabel6.setText("Profile > Pergantian Password");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/reset-password .png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/reset-password .png"))); // NOI18N

        jLabel11.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(102, 102, 102));
        jLabel11.setText("Username");

        lbPassword.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        lbPassword.setForeground(new java.awt.Color(102, 102, 102));
        lbPassword.setText("Password Lama");

        btnSave.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/simpan.png"))); // NOI18N
        btnSave.setText("SIMPAN");

        btnCancel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/batal.png"))); // NOI18N
        btnCancel.setText("BATAL");

        txtUsername.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txtUsername.setSelectionColor(new java.awt.Color(245, 245, 255));

        txtPassLama.setSelectedTextColor(new java.awt.Color(51, 51, 51));
        txtPassLama.setSelectionColor(new java.awt.Color(245, 245, 255));

        lbPassword1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        lbPassword1.setForeground(new java.awt.Color(102, 102, 102));
        lbPassword1.setText("Password Baru");

        txtPassBaru.setSelectedTextColor(new java.awt.Color(51, 51, 51));
        txtPassBaru.setSelectionColor(new java.awt.Color(245, 245, 255));

        lbPassword2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        lbPassword2.setForeground(new java.awt.Color(102, 102, 102));
        lbPassword2.setText("Konfirmasi Password Baru");

        txtKonfirmPassBaru.setSelectedTextColor(new java.awt.Color(51, 51, 51));
        txtKonfirmPassBaru.setSelectionColor(new java.awt.Color(245, 245, 255));

        javax.swing.GroupLayout panelAddLayout = new javax.swing.GroupLayout(panelAdd);
        panelAdd.setLayout(panelAddLayout);
        panelAddLayout.setHorizontalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbPassword)
                            .addComponent(txtPassLama, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel11)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 607, Short.MAX_VALUE)
                        .addComponent(jLabel7)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel6)
                        .addGap(35, 35, 35))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbPassword2)
                            .addComponent(txtKonfirmPassBaru, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbPassword1)
                            .addComponent(txtPassBaru, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        panelAddLayout.setVerticalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(jLabel5)
                    .addComponent(jLabel7)
                    .addComponent(jLabel6))
                .addGap(30, 30, 30)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addComponent(jLabel11)
                .addGap(5, 5, 5)
                .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lbPassword)
                .addGap(5, 5, 5)
                .addComponent(txtPassLama, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbPassword1)
                .addGap(5, 5, 5)
                .addComponent(txtPassBaru, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbPassword2)
                .addGap(5, 5, 5)
                .addComponent(txtKonfirmPassBaru, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(396, Short.MAX_VALUE))
        );

        panelMain.add(panelAdd, "card2");

        add(panelMain, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
     
    }//GEN-LAST:event_txtSearchActionPerformed

    private void tableKategoriMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableKategoriMouseClicked
       
        
    }//GEN-LAST:event_tableKategoriMouseClicked

    private void txtSearchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyTyped
   
    }//GEN-LAST:event_txtSearchKeyTyped

    private void txtSlaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSlaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSlaActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
              
    }//GEN-LAST:event_btnEditActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Castom.JButtonCustom btnCancel;
    private Castom.JButtonCustom btnSave;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel lbPassword;
    private javax.swing.JLabel lbPassword1;
    private javax.swing.JLabel lbPassword2;
    private javax.swing.JPanel panelAdd;
    private javax.swing.JPanel panelMain;
    private javax.swing.ButtonGroup rbKelamin;
    private Castom.JpasswordCustom txtKonfirmPassBaru;
    private Castom.JpasswordCustom txtPassBaru;
    private Castom.JpasswordCustom txtPassLama;
    private Castom.JtextCustom txtUsername;
    // End of variables declaration//GEN-END:variables

    private void actionButton() {
        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pergantianPassword();
                
                
            }
        });
        
        btnCancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetForm();
                
                
            }
        });
    }
    
    
    private void resetForm(){
        txtUsername.setText("Username");
        txtPassLama.setText("Password");
        txtPassBaru.setText("Password");
        txtKonfirmPassBaru.setText("Password");


}

    
    public boolean validateOldPassword(String username, String oldPassword) {

    String encryptedOldPassword = formLogin.getMd5java(oldPassword);

    try {

        String sql = "SELECT 1 FROM akun WHERE username = ? AND password = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);

        pstmt.setString(1, username);
        pstmt.setString(2, encryptedOldPassword);

        ResultSet rs = pstmt.executeQuery();

        return rs.next(); // TRUE jika username + password lama cocok

    } catch (SQLException ex) {
        ex.printStackTrace();
        return false;
    }
}


    public boolean changePassword(String username, String oldPassword, String newPassword) {

    // Enkripsi password lama & baru dengan MD5
    String encryptedOldPassword = formLogin.getMd5java(oldPassword);
    String encryptedNewPassword = formLogin.getMd5java(newPassword);

    try {

        // 1. Cek apakah username + password lama cocok
        String sql = "SELECT 1 FROM akun WHERE username = ? AND password = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, username);
        pstmt.setString(2, encryptedOldPassword);

        ResultSet rs = pstmt.executeQuery();

        // Jika password lama benar
        if (rs.next()) {

            // 2. Update password
            String sqlUpdate = "UPDATE akun SET password = ? WHERE username = ?";
            PreparedStatement pstmtUpdate = conn.prepareStatement(sqlUpdate);

            pstmtUpdate.setString(1, encryptedNewPassword);
            pstmtUpdate.setString(2, username);

            int result = pstmtUpdate.executeUpdate();

            return result > 0; // TRUE jika ada baris yang ter-update
        } else {
            return false; // password lama salah
        }

    } catch (SQLException ex) {
        ex.printStackTrace();
        return false;
    }
}


    
    
    
   private void pergantianPassword() {

    String username = txtUsername.getText().trim();
    String passLama = txtPassLama.getText().trim();
    String passBaru = txtPassBaru.getText().trim();
    String konfirmPassBaru = txtKonfirmPassBaru.getText().trim();

   
    if (!passBaru.equals(konfirmPassBaru)) {
        JOptionPane.showMessageDialog(null, 
            "Konfirmasi password baru tidak sesuai!");
        return; // hentikan proses
    }

    
    if (!validateOldPassword(username, passLama)) {
        JOptionPane.showMessageDialog(null, 
            "Username atau Password lama tidak sesuai!");
        return; // hentikan proses
    }

   
    if (changePassword(username, passLama, passBaru)) {
        JOptionPane.showMessageDialog(null, 
            "Password berhasil diubah!");
    } else {
        JOptionPane.showMessageDialog(null, 
            "Password gagal diubah!");
    }

    resetForm();
}

    
 }