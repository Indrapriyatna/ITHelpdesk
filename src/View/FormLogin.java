package View;

import Config.Database;
import Main.MenuUtama;
import Main.MenuUtama;
import java.awt.Color;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.event.MouseInputAdapter;
import javax.swing.plaf.OptionPaneUI;
import sun.util.logging.PlatformLogger;


public class FormLogin extends javax.swing.JFrame {

    int xx, xy;
    
    private Connection conn;
    
    public FormLogin() {
        initComponents();
        
        conn = Database.getConnection();
        setBackground(new Color(0,0,0,0));

        setActionButton();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelCustom1 = new Castom.PanelCustom();
        eye = new javax.swing.JLabel();
        hideeye = new javax.swing.JLabel();
        password = new javax.swing.JLabel();
        welcome = new javax.swing.JLabel();
        username = new javax.swing.JLabel();
        panelCustom2 = new Castom.PanelCustom();
        lb_image = new javax.swing.JLabel();
        btn_cancel = new javax.swing.JLabel();
        t_password = new Castom.JpasswordCustom();
        btn_login = new Castom.JButtonCustom();
        t_username = new Castom.JtextCustom();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(0, 0, 0));
        setUndecorated(true);
        addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                formMouseDragged(evt);
            }
        });
        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                formMousePressed(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelCustom1.setBackground(new java.awt.Color(255, 255, 255));
        panelCustom1.setRoundBottomLeft(40);
        panelCustom1.setRoundBottomRight(40);
        panelCustom1.setRoundTopLeft(40);
        panelCustom1.setRoundTopRight(40);
        panelCustom1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        eye.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        eye.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/buka.png"))); // NOI18N
        panelCustom1.add(eye, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 200, 30, 30));

        hideeye.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        hideeye.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/tutup.png"))); // NOI18N
        panelCustom1.add(hideeye, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 200, 30, 30));

        password.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        password.setForeground(new java.awt.Color(102, 102, 102));
        password.setText("Password");
        panelCustom1.add(password, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 170, 67, 20));

        welcome.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        welcome.setForeground(new java.awt.Color(51, 51, 51));
        welcome.setText("Welcome");
        panelCustom1.add(welcome, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 40, -1, -1));

        username.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        username.setForeground(new java.awt.Color(102, 102, 102));
        username.setText("Username");
        panelCustom1.add(username, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 88, -1, -1));

        panelCustom2.setBackground(new java.awt.Color(245, 245, 255));
        panelCustom2.setForeground(new java.awt.Color(204, 204, 204));
        panelCustom2.setRoundBottomRight(50);
        panelCustom2.setRoundTopRight(50);

        lb_image.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/IT Login .png"))); // NOI18N

        btn_cancel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/close.png"))); // NOI18N

        javax.swing.GroupLayout panelCustom2Layout = new javax.swing.GroupLayout(panelCustom2);
        panelCustom2.setLayout(panelCustom2Layout);
        panelCustom2Layout.setHorizontalGroup(
            panelCustom2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCustom2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(panelCustom2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelCustom2Layout.createSequentialGroup()
                        .addComponent(lb_image, javax.swing.GroupLayout.PREFERRED_SIZE, 372, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(161, 161, 161))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelCustom2Layout.createSequentialGroup()
                        .addComponent(btn_cancel)
                        .addGap(150, 150, 150))))
        );
        panelCustom2Layout.setVerticalGroup(
            panelCustom2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelCustom2Layout.createSequentialGroup()
                .addGap(3, 3, 3)
                .addComponent(btn_cancel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lb_image)
                .addGap(15, 15, 15))
        );

        panelCustom1.add(panelCustom2, new org.netbeans.lib.awtextra.AbsoluteConstraints(395, 0, 400, 360));

        t_password.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        t_password.setSelectedTextColor(new java.awt.Color(51, 51, 51));
        t_password.setSelectionColor(new java.awt.Color(245, 245, 255));
        panelCustom1.add(t_password, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 195, 295, 40));

        btn_login.setText("LOGIN");
        btn_login.setFont(new java.awt.Font("SansSerif", 0, 18)); // NOI18N
        panelCustom1.add(btn_login, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 271, 295, 40));

        t_username.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        panelCustom1.add(t_username, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 120, 295, 40));

        getContentPane().add(panelCustom1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 360));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void formMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMousePressed
         xx = evt.getX();
         xy = evt.getY();
    }//GEN-LAST:event_formMousePressed

    private void formMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseDragged
        int x = evt.getXOnScreen();
        int y = evt.getYOnScreen();
        this.setLocation(x - xx, y - xy);
    }//GEN-LAST:event_formMouseDragged

    /**
     * @param args the command line arguments 
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FormLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormLogin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel btn_cancel;
    private Castom.JButtonCustom btn_login;
    private javax.swing.JLabel eye;
    private javax.swing.JLabel hideeye;
    private javax.swing.JLabel lb_image;
    private Castom.PanelCustom panelCustom1;
    private Castom.PanelCustom panelCustom2;
    private javax.swing.JLabel password;
    private Castom.JpasswordCustom t_password;
    private Castom.JtextCustom t_username;
    private javax.swing.JLabel username;
    private javax.swing.JLabel welcome;
    // End of variables declaration//GEN-END:variables

    private void setActionButton() {
    eye.addMouseListener(new MouseInputAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            eye.setVisible(false);
            hideeye.setVisible(true);
            t_password.setEchoChar((char) 0);
        }
    });

     hideeye.addMouseListener(new MouseInputAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            eye.setVisible(true);
            hideeye.setVisible(false);
            t_password.setEchoChar('*');
        }
    });

     btn_login.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            prosesLogin();
        }
    });
     
     btn_cancel.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            dispose();
            System.exit(0);
        }
    });
     
     t_username.addKeyListener(new KeyAdapter() {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                t_password.requestFocus();
            }
        }
    });
     t_password.addKeyListener(new KeyAdapter() {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                prosesLogin();
            }
        }
    });
}

    
    public String getMd5java(String message) {
    String digest = null;
    try {
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] hash = md.digest(message.getBytes("UTF-8")); 

        StringBuilder sb = new StringBuilder(2 * hash.length);
        for (byte b : hash) {
            sb.append(String.format("%02x", b & 0xff));
        }
        digest = sb.toString();
    } catch (Exception e) {
        Logger.getLogger(FormLogin.class.getName()).log(Level.SEVERE, null, e);
    }
    return digest;
}
    
    private boolean validasiInput(){
        boolean valid = false;
        if(t_username.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(this,"Username tidak boleh kosong");
        }else if (t_password.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(this,"Psssword tidak boleh kosong");
        }else{
            valid = true;
        }
        return valid;
    }
    
    private Map<String, String> checkLogin(String username, String password){
        Map<String, String> result = new HashMap<>();
        
        if(conn != null){
            try {
                String sql = "SELECT * FROM akun WHERE username=? AND password=?";
                PreparedStatement st = conn.prepareStatement(sql);
                st.setString (1, username);
                st.setString (2, password);
                
                ResultSet rs = st.executeQuery();
                if(rs.next()){
                    result.put("id_user", rs.getString("id_user"));
                    result.put("nama", rs.getString("nama"));
                    result.put("jenis", rs.getString("jenis"));
                    return result;
                }
            }catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return null;
    }
    
    private void prosesLogin(){
        if(validasiInput()){
            String username = t_username.getText();
            String password = new String(t_password.getPassword());
            String hashedPassword = getMd5java(password);
            
            Map<String, String> loginResult = checkLogin(username, hashedPassword);
            
            if(loginResult !=null){
                String userID = loginResult.get("id_user");
                String namaUser = loginResult.get("nama");
                String jabatan = loginResult.get("jenis");
                        
                
                MenuUtama mn = new MenuUtama(userID, namaUser, jabatan);
                mn.setVisible(true);
                mn.revalidate();
                
                dispose();
            }else{
            JOptionPane.showMessageDialog(this, "Username dan Password Salah ! ", "Pesan", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    }
}
