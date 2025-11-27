package View.Master;

import com.mysql.cj.protocol.Resultset;
import Config.Database;
import View.FormLogin;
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


public final class MenuPengguna extends javax.swing.JPanel {
  
    private final Connection conn;
    private FormLogin formLogin;
    
    private DefaultTableModel model;
    private DefaultTableModel model2;
    String username, password, email, id_user, nama, jenis, created_at, updated_at ;
    
    public MenuPengguna() {
       initComponents();
       
       conn = Database.getConnection();
       formLogin = new FormLogin();
       
       model = new DefaultTableModel();
        tabel_pengguna.setModel(model);
        model.addColumn("ID Pengguna");
        model.addColumn("Nama Pegawai");
        model.addColumn("Email");
        model.addColumn("Jabatan");
        model.addColumn("Username");
        model.addColumn("Password");
        
        
        
        
        
        model2 = new DefaultTableModel();
        tabel_pegawai.setModel(model2);
        model2.addColumn("ID Pegawai");
        model2.addColumn("Nama Pegawai");
        model2.addColumn("Email");
        model2.addColumn("Jabatan");
        
        GetDataPengguna();
        GetDataPegawai();
        loadData();
    
    }
        
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        rbKelamin = new javax.swing.ButtonGroup();
        panelMain = new javax.swing.JPanel();
        panelView = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        btnTambah = new Castom.JButtonCustom();
        btnCancel1 = new Castom.JButtonCustom();
        btnHapus = new Castom.JButtonCustom();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabel_pengguna = new Castom.JTable_Custom();
        txt_caripengguna = new Castom.JtextCustom();
        panelAdd = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        cbo_jabatan = new javax.swing.JComboBox<>();
        jLabel17 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        lbPassword = new javax.swing.JLabel();
        btnSave = new Castom.JButtonCustom();
        btnCancel2 = new Castom.JButtonCustom();
        txt_idpengguna = new Castom.JtextCustom();
        txt_nama = new Castom.JtextCustom();
        txt_username = new Castom.JtextCustom();
        txt_email = new Castom.JtextCustom();
        txt_password = new Castom.JpasswordCustom();
        jScrollPane3 = new javax.swing.JScrollPane();
        tabel_pegawai = new Castom.JTable_Custom();
        txt_caripegawai = new Castom.JtextCustom();

        setLayout(new java.awt.CardLayout());

        panelMain.setBackground(new java.awt.Color(255, 255, 255));
        panelMain.setPreferredSize(new java.awt.Dimension(1784, 889));
        panelMain.setLayout(new java.awt.CardLayout());

        panelView.setBackground(new java.awt.Color(255, 255, 255));
        panelView.setPreferredSize(new java.awt.Dimension(1784, 889));

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setText("Data Pengguna");

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Master Data > Pengguna");

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/pengguna.png"))); // NOI18N

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/pengguna.png"))); // NOI18N

        btnTambah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/tambah.png"))); // NOI18N
        btnTambah.setText("TAMBAH");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        btnCancel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/batal.png"))); // NOI18N
        btnCancel1.setText("BATAL");
        btnCancel1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancel1ActionPerformed(evt);
            }
        });

        btnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/hapuss .png"))); // NOI18N
        btnHapus.setText("HAPUS");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        tabel_pengguna.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabel_penggunaMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tabel_pengguna);

        txt_caripengguna.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txt_caripengguna.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txt_caripenggunaKeyTyped(evt);
            }
        });

        javax.swing.GroupLayout panelViewLayout = new javax.swing.GroupLayout(panelView);
        panelView.setLayout(panelViewLayout);
        panelViewLayout.setHorizontalGroup(
            panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelViewLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addComponent(btnTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(btnCancel1, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txt_caripengguna, javax.swing.GroupLayout.PREFERRED_SIZE, 408, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1140, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelViewLayout.setVerticalGroup(
            panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelViewLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2)
                    .addComponent(jLabel4)
                    .addComponent(jLabel1))
                .addGap(18, 18, 18)
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnCancel1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(txt_caripengguna, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 700, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelMain.add(panelView, "card2");

        panelAdd.setBackground(new java.awt.Color(255, 255, 255));
        panelAdd.setPreferredSize(new java.awt.Dimension(1784, 889));

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("Tambah Data Pengguna");

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 102, 102));
        jLabel6.setText("Master Data > Pengguna");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/pengguna.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/pengguna.png"))); // NOI18N

        jLabel9.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(102, 102, 102));
        jLabel9.setText("ID Pengguna ");

        jLabel16.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(102, 102, 102));
        jLabel16.setText("Nama ");

        jLabel11.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(102, 102, 102));
        jLabel11.setText("Username");

        cbo_jabatan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pilih Jabatan", "Admin", "User", " " }));

        jLabel17.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(102, 102, 102));
        jLabel17.setText("Email");

        jLabel13.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(102, 102, 102));
        jLabel13.setText("Jabatan");

        lbPassword.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        lbPassword.setForeground(new java.awt.Color(102, 102, 102));
        lbPassword.setText("Password");

        btnSave.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/simpan.png"))); // NOI18N
        btnSave.setText("SIMPAN");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        btnCancel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/batal.png"))); // NOI18N
        btnCancel2.setText("BATAL");
        btnCancel2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancel2ActionPerformed(evt);
            }
        });

        txt_idpengguna.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txt_idpengguna.setSelectionColor(new java.awt.Color(245, 245, 255));

        txt_nama.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txt_nama.setSelectionColor(new java.awt.Color(245, 245, 255));

        txt_username.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txt_username.setSelectionColor(new java.awt.Color(245, 245, 255));

        txt_email.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txt_email.setSelectionColor(new java.awt.Color(245, 245, 255));

        txt_password.setSelectedTextColor(new java.awt.Color(51, 51, 51));
        txt_password.setSelectionColor(new java.awt.Color(245, 245, 255));

        tabel_pegawai.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabel_pegawaiMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tabel_pegawai);

        txt_caripegawai.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txt_caripegawai.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txt_caripegawaiKeyTyped(evt);
            }
        });

        javax.swing.GroupLayout panelAddLayout = new javax.swing.GroupLayout(panelAdd);
        panelAdd.setLayout(panelAddLayout);
        panelAddLayout.setHorizontalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 1168, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(btnCancel2, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(txt_email, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txt_caripegawai, javax.swing.GroupLayout.PREFERRED_SIZE, 408, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelAddLayout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel5)
                                .addGap(623, 623, 623)
                                .addComponent(jLabel7)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createSequentialGroup()
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel17)
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txt_idpengguna, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
                                        .addComponent(jLabel9))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel16)
                                        .addComponent(txt_nama, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel13)
                                .addComponent(cbo_jabatan, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lbPassword)
                                .addComponent(txt_password, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txt_username, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel11))
                            .addGap(11, 11, 11))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelAddLayout.setVerticalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jLabel5))
                        .addGap(30, 30, 30)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCancel2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(jLabel6))))
                .addGap(47, 47, 47)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addComponent(jLabel13)
                        .addGap(5, 5, 5)
                        .addComponent(cbo_jabatan, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel11)
                        .addGap(5, 5, 5)
                        .addComponent(txt_username, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lbPassword)
                        .addGap(5, 5, 5)
                        .addComponent(txt_password, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(36, 36, 36)
                        .addComponent(txt_caripegawai, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addGap(5, 5, 5)
                        .addComponent(txt_idpengguna, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txt_nama, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addComponent(jLabel16)
                                .addGap(47, 47, 47)))
                        .addGap(10, 10, 10)
                        .addComponent(jLabel17)
                        .addGap(5, 5, 5)
                        .addComponent(txt_email, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(89, 89, 89)))
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelMain.add(panelAdd, "card2");

        add(panelMain, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        panelMain.removeAll();                
        panelMain.add(panelAdd);             
        panelMain.repaint();                 
        panelMain.revalidate();
        
        Nonaktif();
       
        txt_idpengguna.setText(setidPengguna());
    if (btnTambah.getText().equals("UBAH")) {
         dataTabel();
        btnSave.setText("PERBARUI");
    }

    }//GEN-LAST:event_btnTambahActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
     
    }//GEN-LAST:event_txtSearchActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
      deleteData();
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnCancel2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancel2ActionPerformed
       showPanel();
    }//GEN-LAST:event_btnCancel2ActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
       if (btnSave.getText().equals("TAMBAH")) {
    btnSave.setText("SIMPAN");
} else if (btnSave.getText().equals("SIMPAN")) {
     insertData();
} else if (btnSave.getText().equals("PERBARUI")) {
     updateData();
}


    }//GEN-LAST:event_btnSaveActionPerformed

    private void tableKategoriMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableKategoriMouseClicked
       
        
    }//GEN-LAST:event_tableKategoriMouseClicked

    private void txtSearchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyTyped
   
    }//GEN-LAST:event_txtSearchKeyTyped

    private void txtSlaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSlaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSlaActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
              
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnCancel1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancel1ActionPerformed
        showPanel();
        loadData();
    }//GEN-LAST:event_btnCancel1ActionPerformed

    private void tabel_penggunaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabel_penggunaMouseClicked
        
        if(btnTambah.getText().equals("TAMBAH")){
            btnTambah.setText("UBAH");
            btnHapus.setVisible(true);
            btnCancel1.setVisible(true);
            
            SelectDataPengguna();
        }
        
    }//GEN-LAST:event_tabel_penggunaMouseClicked

    private void txt_caripenggunaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_caripenggunaKeyTyped
    CariPengguna();
    }//GEN-LAST:event_txt_caripenggunaKeyTyped

    private void tabel_pegawaiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabel_pegawaiMouseClicked
       SelectDataPegawai();
    }//GEN-LAST:event_tabel_pegawaiMouseClicked

    private void txt_caripegawaiKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_caripegawaiKeyTyped
        CariPegawai();
    }//GEN-LAST:event_txt_caripegawaiKeyTyped


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Castom.JButtonCustom btnCancel1;
    private Castom.JButtonCustom btnCancel2;
    private Castom.JButtonCustom btnHapus;
    private Castom.JButtonCustom btnSave;
    private Castom.JButtonCustom btnTambah;
    private javax.swing.JComboBox<String> cbo_jabatan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lbPassword;
    private javax.swing.JPanel panelAdd;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel panelView;
    private javax.swing.ButtonGroup rbKelamin;
    private Castom.JTable_Custom tabel_pegawai;
    private Castom.JTable_Custom tabel_pengguna;
    private Castom.JtextCustom txt_caripegawai;
    private Castom.JtextCustom txt_caripengguna;
    private Castom.JtextCustom txt_email;
    private Castom.JtextCustom txt_idpengguna;
    private Castom.JtextCustom txt_nama;
    private Castom.JpasswordCustom txt_password;
    private Castom.JtextCustom txt_username;
    // End of variables declaration//GEN-END:variables

    private void loadData() {
    GetDataPengguna();
    btnHapus.setVisible(false);
    btnCancel1.setVisible(false);
    
        username = txt_username.getText();
        password = txt_password.getText();
        email = txt_email.getText();
        jenis = (String)cbo_jabatan.getSelectedItem();
        id_user = txt_idpengguna.getText();
        created_at = null;
        updated_at = null;
}
    
    private void showPanel(){
        panelMain.removeAll();
        panelMain.add(new MenuPengguna());
        panelMain.repaint();
        panelMain.revalidate();
    }
    
    public void Nonaktif(){
        txt_idpengguna.setEnabled(false);
        txt_nama.setEnabled(false);
        txt_email.setEnabled(false);
        cbo_jabatan.setEnabled(false);
       
    }
    
     public void resetForm() {
    txt_username.setText("");
    txt_password.setText("");
    txt_email.setText("");
    txt_idpengguna.setText("");
    txt_nama.setText("");
    cbo_jabatan.setSelectedItem("Tidak dipilih");
}

    
    public void GetDataPengguna(){
    model.getDataVector().removeAllElements();
    model.fireTableDataChanged();

    String sql = "SELECT * FROM akun";

    try (PreparedStatement st = conn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {

        while (rs.next()) {
            Object[] obj = new Object[6];
            obj[0] = rs.getString("id_user");
            obj[1] = rs.getString("nama");
            obj[2] = rs.getString("email");
            obj[3] = rs.getString("jenis");
            obj[4] = rs.getString("username");
            obj[5] = rs.getString("password");
            
           
          
            

            model.addRow(obj);
        }

    } catch(SQLException error){
        JOptionPane.showMessageDialog(null, error.getMessage());
    }
}

    
    public void GetDataPegawai(){
    model2.getDataVector().removeAllElements();
    model2.fireTableDataChanged();

    String sql = "SELECT * FROM pegawai";

    try {
        Statement stat = conn.createStatement(); 
        ResultSet rs = stat.executeQuery(sql);

        while (rs.next()) {
            Object[] obj = new Object[4];
            obj[0] = rs.getString("id_pegawai");
            obj[1] = rs.getString("nama");
            obj[2] = rs.getString("email");
            obj[3] = rs.getString("jabatan");

            model2.addRow(obj);
        }

        rs.close();
        stat.close();
    } catch (SQLException error) {
        JOptionPane.showMessageDialog(null, error.getMessage());
    }
}

    public void SelectDataPengguna(){
    int i = tabel_pengguna.getSelectedRow();

    if (i == -1) {
        return;
    }
   
    txt_username.setText(model.getValueAt(i, 0).toString());
    txt_password.setText(model.getValueAt(i, 1).toString());
    txt_nama.setText(model.getValueAt(i, 2).toString());
    txt_email.setText(model.getValueAt(i, 3).toString());    
    cbo_jabatan.setSelectedItem(model.getValueAt(i, 4).toString());
}


    public void SelectDataPegawai() {
    int i = tabel_pegawai.getSelectedRow();
    if (i == -1) {
        return; 
    }

    
    txt_nama.setText(model2.getValueAt(i, 1).toString());      // nama
    txt_email.setText(model2.getValueAt(i, 2).toString());     // email
    cbo_jabatan.setSelectedItem(model2.getValueAt(i, 3).toString()); // jabatan

 
}


    
    private String setidPengguna() {
    String urutan = "";
    Date now = new Date();
    SimpleDateFormat sdf = new SimpleDateFormat("yyMM");
    String bulanTahun = sdf.format(now); // Misalnya: 2506

    String sql = "SELECT RIGHT(id_user, 3) AS nomor " +
                 "FROM akun " +
                 "WHERE id_user LIKE ? " +
                 "ORDER BY id_user DESC LIMIT 1";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setString(1, "PGA" + bulanTahun + "%");

        ResultSet rs = st.executeQuery();
        if (rs.next()) {
            int nomor = Integer.parseInt(rs.getString("nomor")) + 1;
            urutan = "PGA" + bulanTahun + String.format("%03d", nomor);
        } else {
            urutan = "PGA" + bulanTahun + "001";
        }

    } catch (SQLException e) {
        Logger.getLogger(MenuPegawai.class.getName()).log(Level.SEVERE, null, e);
    }

    return urutan;
}
    
     public void insertData() {
    String idPengguna = setidPengguna();
    String username = txt_username.getText().trim();
    String password = formLogin.getMd5java(txt_password.getText());
    String nama = txt_nama.getText().trim();
    String email = txt_email.getText().trim();    
    String jenis = (String) cbo_jabatan.getSelectedItem();

    // Validasi jabatan
    if (jenis == null || jenis.trim().equals("") || jenis.equalsIgnoreCase("Tidak dipilih")) {
        JOptionPane.showMessageDialog(null, "Silakan pilih jabatan terlebih dahulu!");
        return;
    }

    // Validasi sederhana input wajib
    if (username.equals("") || email.equals("") || idPengguna.equals("")) {
        JOptionPane.showMessageDialog(null, "Pastikan semua data sudah diisi!");
        return;
    }

    String sql = "INSERT INTO akun "
               + "(id_user, username, password, nama, email , jenis, created_at, updated_at) "
               + "VALUES (?, ?, ?, ?, ?, ?, NOW(), NOW())";

    try (PreparedStatement p = conn.prepareStatement(sql)) {
        
        p.setString(1, idPengguna);
        p.setString(2, username);
        p.setString(3, password);
        p.setString(4, nama);
        p.setString(5, email); 
        p.setString(6, jenis);
        

        p.executeUpdate();

        JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan");
            resetForm();
            loadData();
            showPanel();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + e.getMessage());
    } finally {
        GetDataPengguna();
        
    }
}
     
  
   
   private void dataTabel() {
    panelView.setVisible(false);
    panelAdd.setVisible(true);

    int row = tabel_pengguna.getSelectedRow();
    if (row == -1) return;

    
    jLabel5.setText("Perbarui Data Pengguna");
    
    txt_idpengguna.setEnabled(false);
    lbPassword.setVisible(false);
    txt_password.setVisible(false);
    
    txt_idpengguna.setText(model.getValueAt(row, 0).toString());
    txt_username.setText(model.getValueAt(row, 1).toString());
    txt_password.setText(model.getValueAt(row, 2).toString());
    txt_nama.setText(model.getValueAt(row, 3).toString());
    txt_email.setText(model.getValueAt(row, 4).toString());
    cbo_jabatan.setSelectedItem(model.getValueAt(row, 5).toString());
    
}
   
  private void updateData() {
    String id_user = txt_idpengguna.getText().trim();
    String username = txt_username.getText().trim();
    String password = formLogin.getMd5java(txt_password.getText());
    String nama = txt_nama.getText().trim();
    String email = txt_email.getText().trim();       
    String jenis = (String) cbo_jabatan.getSelectedItem();

    if (username.equals("")) {
        JOptionPane.showMessageDialog(null, "Username tidak boleh kosong!");
        return;
    }

    if (jenis == null || jenis.equals("") || jenis.equalsIgnoreCase("Tidak dipilih")) {
        JOptionPane.showMessageDialog(null, "Silakan pilih jabatan terlebih dahulu!");
        return;
    }

    String sql = "UPDATE akun SET "
               + "username = ?, "
               + "password = ?, "
               + "nama = ?, "
               + "email = ?, "
               + "jenis = ?, "
               + "updated_at = NOW() "
               + "WHERE id_user = ?";   // ← PERBAIKAN

    try (PreparedStatement p = conn.prepareStatement(sql)) {

        p.setString(1, username);
        p.setString(2, password);
        p.setString(3, email);
        p.setString(4, nama);
        p.setString(5, jenis);
        p.setString(6, id_user);  // WHERE id_user=?

        int result = p.executeUpdate();

        if (result > 0) {
            JOptionPane.showMessageDialog(null, "Data berhasil diperbarui!");
            resetForm();
            loadData();
            showPanel();
        } else {
            JOptionPane.showMessageDialog(null, "Data tidak ditemukan atau gagal diperbarui!");
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + e.getMessage());
    } finally {
        GetDataPengguna();
    }
}




   
    
    private void deleteData() {
    int selectedRow = tabel_pengguna.getSelectedRow();
    
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(null, "Pilih dulu data yang ingin dihapus!");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(null,
        "Apakah yakin ingin menghapus data ini?",
        "Konfirmasi Hapus Data",
        JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        String id = tabel_pengguna.getValueAt(selectedRow, 1).toString();
        try {
            String sql = "DELETE FROM akun WHERE username=?";
            try (PreparedStatement st = conn.prepareStatement(sql)) {
                st.setString(1, id);
                int rowDeleted = st.executeUpdate();
                if (rowDeleted > 0) {
                    JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus!");
                } else {
                    JOptionPane.showMessageDialog(null, "Data Gagal Dihapus");
                }
            }
        } catch (SQLException e) {
            Logger.getLogger(MenuPengguna.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + e.getMessage());
        }
    }
     resetForm();
     loadData();
     showPanel();
    
    }

    
      public void CariPegawai() {
    model2.setRowCount(0); 

    try {
        String key = txt_caripegawai.getText().trim();

        String sql = "SELECT * FROM pegawai WHERE nama LIKE '%" + key + "%'";

        Statement stat = conn.createStatement();
        ResultSet rs = stat.executeQuery(sql);

        while (rs.next()) {
            Object[] obj = new Object[3];
            obj[0] = rs.getString("nama");
            obj[1] = rs.getString("email");
            obj[2] = rs.getString("jabatan");

            model2.addRow(obj);
        }

        rs.close();
        stat.close();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, 
            "Error Cari Pegawai : " + e.getMessage());
    }
}

    
     
   public void CariPengguna() {
    model.setRowCount(0); 

    try {
        String key = txt_caripengguna.getText().trim();

        String sql = "SELECT * FROM akun WHERE username LIKE '%" + key + "%'";

        Statement stat = conn.createStatement();
        ResultSet rs = stat.executeQuery(sql);

        while (rs.next()) {
            Object[] ob = new Object[7];
            ob[0] = rs.getString("id_user");           
            ob[1] = rs.getString("nama");
            ob[2] = rs.getString("email");
            ob[3] = rs.getString("jenis");
            ob[4] = rs.getString("username");
            ob[5] = rs.getString("password");
            
            
            

            model.addRow(ob);
        }

        rs.close();
        stat.close();

    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
}
   
 
    
    
    
 }