package View.Master;

import com.mysql.cj.protocol.Resultset;
import config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public final class MenuPegawaii extends javax.swing.JPanel {
  
    private final Connection conn;
    public MenuPegawaii() {
       initComponents();
       
       conn = Database.getConnection();
       setTabelModel();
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
        txtSerch = new Castom.JtextCustom();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablePegawai = new Castom.JTable_Custom();
        panelAdd = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        cboJabatan = new javax.swing.JComboBox<>();
        txtNama = new Castom.JtextCustom();
        txtId = new Castom.JtextCustom();
        jLabel17 = new javax.swing.JLabel();
        txtEmail = new Castom.JtextCustom();
        jLabel13 = new javax.swing.JLabel();
        rb_Laki = new javax.swing.JRadioButton();
        rb_Perempuan = new javax.swing.JRadioButton();
        jLabel15 = new javax.swing.JLabel();
        dateTanggal = new com.toedter.calendar.JDateChooser();
        txtTelepon = new Castom.JtextCustom();
        jLabel18 = new javax.swing.JLabel();
        btnSave = new Castom.JButtonCustom();
        btnCancel2 = new Castom.JButtonCustom();

        setLayout(new java.awt.CardLayout());

        panelMain.setBackground(new java.awt.Color(255, 255, 255));
        panelMain.setPreferredSize(new java.awt.Dimension(1784, 889));
        panelMain.setLayout(new java.awt.CardLayout());

        panelView.setBackground(new java.awt.Color(255, 255, 255));
        panelView.setPreferredSize(new java.awt.Dimension(1784, 889));

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setText("Data Pegawai");

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Master Data > Pegawai");

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/pegawaii.png"))); // NOI18N

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/pegawaii.png"))); // NOI18N

        btnTambah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/add .png"))); // NOI18N
        btnTambah.setText("TAMBAH");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        btnCancel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/edit (2).png"))); // NOI18N
        btnCancel1.setText("CANCEL");
        btnCancel1.setFillClick(new java.awt.Color(0, 153, 51));
        btnCancel1.setFillOriginal(new java.awt.Color(0, 255, 51));
        btnCancel1.setFillOver(new java.awt.Color(0, 153, 0));
        btnCancel1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancel1ActionPerformed(evt);
            }
        });

        btnHapus.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/trash (1).png"))); // NOI18N
        btnHapus.setText("HAPUS");
        btnHapus.setFillClick(new java.awt.Color(153, 0, 51));
        btnHapus.setFillOriginal(new java.awt.Color(255, 0, 51));
        btnHapus.setFillOver(new java.awt.Color(204, 0, 51));
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        txtSerch.setText("Search");
        txtSerch.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N
        txtSerch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSerchActionPerformed(evt);
            }
        });
        txtSerch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtSerchKeyTyped(evt);
            }
        });

        tablePegawai.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tablePegawai.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablePegawaiMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablePegawai);

        javax.swing.GroupLayout panelViewLayout = new javax.swing.GroupLayout(panelView);
        panelView.setLayout(panelViewLayout);
        panelViewLayout.setHorizontalGroup(
            panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelViewLayout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelViewLayout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelViewLayout.createSequentialGroup()
                        .addComponent(btnTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(40, 40, 40)
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(40, 40, 40)
                        .addComponent(btnCancel1, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtSerch, javax.swing.GroupLayout.PREFERRED_SIZE, 603, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 1510, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(33, Short.MAX_VALUE))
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
                        .addComponent(btnTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnCancel1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(txtSerch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 724, Short.MAX_VALUE)
                .addContainerGap())
        );

        panelMain.add(panelView, "card2");

        panelAdd.setBackground(new java.awt.Color(255, 255, 255));
        panelAdd.setPreferredSize(new java.awt.Dimension(1784, 889));

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("Tambah Data Pegawai");

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 102, 102));
        jLabel6.setText("Master Data > Pegawai");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/pegawaii.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/pegawaii.png"))); // NOI18N

        jLabel9.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(102, 102, 102));
        jLabel9.setText("ID Pegawai");

        jLabel16.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(102, 102, 102));
        jLabel16.setText("Nama Pegawai");

        jLabel11.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(102, 102, 102));
        jLabel11.setText("Jabatan");

        cboJabatan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Admin", "User", "IT Suport", "IT Manager" }));

        txtNama.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N
        txtNama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNamaActionPerformed(evt);
            }
        });

        txtId.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N
        txtId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdActionPerformed(evt);
            }
        });

        jLabel17.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(102, 102, 102));
        jLabel17.setText("Email");

        txtEmail.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N
        txtEmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEmailActionPerformed(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(102, 102, 102));
        jLabel13.setText("Jenis Kelamin");

        rb_Laki.setBackground(new java.awt.Color(255, 255, 255));
        rb_Laki.setText("Laki-Laki");

        rb_Perempuan.setBackground(new java.awt.Color(255, 255, 255));
        rb_Perempuan.setText("Perempuan");

        jLabel15.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(102, 102, 102));
        jLabel15.setText("Tanggal Bergabung");

        txtTelepon.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N
        txtTelepon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTeleponActionPerformed(evt);
            }
        });

        jLabel18.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(102, 102, 102));
        jLabel18.setText("Telepon");

        btnSave.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/save1.png"))); // NOI18N
        btnSave.setText("SIMPAN");
        btnSave.setFillOriginal(new java.awt.Color(0, 153, 255));
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        btnCancel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/close1.png"))); // NOI18N
        btnCancel2.setText("BATAL");
        btnCancel2.setFillClick(new java.awt.Color(153, 0, 51));
        btnCancel2.setFillOriginal(new java.awt.Color(255, 102, 0));
        btnCancel2.setFillOver(new java.awt.Color(204, 102, 0));
        btnCancel2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancel2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelAddLayout = new javax.swing.GroupLayout(panelAdd);
        panelAdd.setLayout(panelAddLayout);
        panelAddLayout.setHorizontalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel5)
                        .addGap(583, 583, 583)
                        .addComponent(jLabel7)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(dateTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, 402, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel9)
                        .addComponent(txtNama, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel16)
                        .addComponent(txtEmail, javax.swing.GroupLayout.DEFAULT_SIZE, 1079, Short.MAX_VALUE)
                        .addComponent(jLabel17)
                        .addComponent(jLabel13)
                        .addComponent(rb_Laki)
                        .addGroup(panelAddLayout.createSequentialGroup()
                            .addGap(129, 129, 129)
                            .addComponent(rb_Perempuan))
                        .addComponent(jLabel15)
                        .addComponent(jLabel11)
                        .addComponent(txtTelepon, javax.swing.GroupLayout.DEFAULT_SIZE, 1079, Short.MAX_VALUE)
                        .addComponent(jLabel18)
                        .addGroup(panelAddLayout.createSequentialGroup()
                            .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(41, 41, 41)
                            .addComponent(btnCancel2, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(txtId, javax.swing.GroupLayout.DEFAULT_SIZE, 1079, Short.MAX_VALUE)
                        .addComponent(cboJabatan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(680, Short.MAX_VALUE))
        );
        panelAddLayout.setVerticalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel8))
                        .addGap(38, 38, 38)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCancel2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(31, 31, 31)
                        .addComponent(jLabel9))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(jLabel6))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(jLabel16)
                .addGap(10, 10, 10)
                .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel17)
                .addGap(10, 10, 10)
                .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rb_Laki)
                    .addComponent(rb_Perempuan))
                .addGap(18, 18, 18)
                .addComponent(jLabel11)
                .addGap(10, 10, 10)
                .addComponent(cboJabatan, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel18)
                .addGap(10, 10, 10)
                .addComponent(txtTelepon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel15)
                .addGap(18, 18, 18)
                .addComponent(dateTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(111, Short.MAX_VALUE))
        );

        panelMain.add(panelAdd, "card2");

        add(panelMain, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
panelMain.removeAll();                
panelMain.add(panelAdd);             
panelMain.repaint();                 
panelMain.revalidate();              

txtId.setText(setidPegawai()); 
if (btnTambah.getText().equals("UBAH")) {
        dataTabel();
        btnSave.setText("PERBARUI");
    }

    }//GEN-LAST:event_btnTambahActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchActionPerformed

    private void btnCancel1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancel1ActionPerformed
           showPanel();
           loadData();
    }//GEN-LAST:event_btnCancel1ActionPerformed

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
        if(btnTambah.getText().equals("TAMBAH")){
            btnTambah.setText("UBAH");
            btnHapus.setVisible(true);
            btnCancel1.setVisible(true);
        }
        
    }//GEN-LAST:event_tableKategoriMouseClicked

    private void txtSearchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyTyped
       searchData();
    }//GEN-LAST:event_txtSearchKeyTyped

    private void txtSlaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSlaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSlaActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed

    }//GEN-LAST:event_btnEditActionPerformed

    private void txtSerchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSerchActionPerformed

    }//GEN-LAST:event_txtSerchActionPerformed

    private void txtNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNamaActionPerformed

    private void txtIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdActionPerformed

    private void txtEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEmailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEmailActionPerformed

    private void txtTeleponActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTeleponActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTeleponActionPerformed

    private void tablePegawaiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablePegawaiMouseClicked
      
        if (btnTambah.getText().equals("TAMBAH")) {
        btnTambah.setText("UBAH");            
        btnHapus.setVisible(true);        
        btnCancel1.setVisible(true);        
    
}
    }//GEN-LAST:event_tablePegawaiMouseClicked

    private void txtSerchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSerchKeyTyped
        searchData();
    }//GEN-LAST:event_txtSerchKeyTyped


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Castom.JButtonCustom btnCancel1;
    private Castom.JButtonCustom btnCancel2;
    private Castom.JButtonCustom btnHapus;
    private Castom.JButtonCustom btnSave;
    private Castom.JButtonCustom btnTambah;
    private javax.swing.JComboBox<String> cboJabatan;
    private com.toedter.calendar.JDateChooser dateTanggal;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelAdd;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel panelView;
    private javax.swing.ButtonGroup rbKelamin;
    private javax.swing.JRadioButton rb_Laki;
    private javax.swing.JRadioButton rb_Perempuan;
    private Castom.JTable_Custom tablePegawai;
    private Castom.JtextCustom txtEmail;
    private Castom.JtextCustom txtId;
    private Castom.JtextCustom txtNama;
    private Castom.JtextCustom txtSerch;
    private Castom.JtextCustom txtTelepon;
    // End of variables declaration//GEN-END:variables

   private void loadData() {
    getData((DefaultTableModel) tablePegawai.getModel());
    btnHapus.setVisible(false);
    btnCancel1.setVisible(false);
}
    
    private void showPanel(){
        panelMain.removeAll();
        panelMain.add(new MenuPegawaii());
        panelMain.repaint();
        panelMain.revalidate();
        
    }
  private void resetForm() {
    txtId.setText("");
    txtNama.setText("");
    txtEmail.setText("");
    txtTelepon.setText("");
    cboJabatan.setSelectedIndex(0);
    rb_Laki.setSelected(false);
    rb_Perempuan.setSelected(false);
    dateTanggal.setDate(null); 
}



   private void setTabelModel() {
    DefaultTableModel model = new DefaultTableModel();
    
    model.addColumn("ID");
    model.addColumn("Nama Pegawai");
    model.addColumn("Email");
    model.addColumn("Jenis Kelamin");
    model.addColumn("Jabatan");
    model.addColumn("Telepon");
    model.addColumn("Tanggal Bergabung");

    tablePegawai.setModel(model);
}


  private void getData(DefaultTableModel model) {
    model.setRowCount(0); // Hapus semua baris sebelumnya

    String sql = "SELECT * FROM pegawaii"; // Sesuaikan dengan nama tabel Anda

    try (PreparedStatement st = conn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {

        while (rs.next()) {
            String idPegawai = rs.getString("id_pegawai");
            String nama = rs.getString("nama");
            String email = rs.getString("email");
            String jenisKelamin = rs.getString("jenis_kelamin");
            String jabatan = rs.getString("jabatan");
            String telepon = rs.getString("telepon");
            String tanggal = rs.getString("tanggal_bergabung");

            Object[] rowData = {
                idPegawai, nama, email, jenisKelamin, jabatan, telepon, tanggal
            };

            model.addRow(rowData);
        }

    } catch (SQLException e) {
        Logger.getLogger(MenuPegawaii.class.getName()).log(Level.SEVERE, null, e);
    }
}




   private String setidPegawai() {
    String urutan = "";
    Date now = new Date();
    SimpleDateFormat sdf = new SimpleDateFormat("yyMM");
    String bulanTahun = sdf.format(now); // Misalnya: 2506

    String sql = "SELECT RIGHT(id_pegawai, 3) AS nomor " +
                 "FROM pegawaii " +
                 "WHERE id_pegawai LIKE ? " +
                 "ORDER BY id_pegawai DESC LIMIT 1";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setString(1, "PGI" + bulanTahun + "%");

        ResultSet rs = st.executeQuery();
        if (rs.next()) {
            int nomor = Integer.parseInt(rs.getString("nomor")) + 1;
            urutan = "PGI" + bulanTahun + String.format("%03d", nomor);
        } else {
            urutan = "PGI" + bulanTahun + "001";
        }

    } catch (SQLException e) {
        Logger.getLogger(MenuPegawaii.class.getName()).log(Level.SEVERE, null, e);
    }

    return urutan;
}


private void insertData() {
    String idPegawai = setidPegawai();
    String namaPegawai = txtNama.getText().trim();
    String email = txtEmail.getText().trim();
    String jenisKelamin = rb_Laki.isSelected() ? "Laki-Laki" : (rb_Perempuan.isSelected() ? "Perempuan" : "");
    String jabatan = cboJabatan.getSelectedItem() != null ? cboJabatan.getSelectedItem().toString().trim() : "";
    String telepon = txtTelepon.getText().trim();

    // Validasi tanggal
    java.util.Date tanggal = dateTanggal.getDate(); // JDateChooser
    if (tanggal == null) {
        JOptionPane.showMessageDialog(this, "Tanggal bergabung belum dipilih.");
        return;
    }

    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    String tanggalBergabung = sdf.format(tanggal);

    // Validasi input kosong
    if (namaPegawai.isEmpty() || email.isEmpty() || jenisKelamin.isEmpty() ||
        jabatan.isEmpty() || telepon.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Validasi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    String sql = "INSERT INTO perangkat_id (id_pegawai, nama, email, jenis_kelamin, jabatan, telepon, tanggal_bergabung) " +
                 "VALUES (?, ?, ?, ?, ?, ?, ?)";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setString(1, idPegawai);
        st.setString(2, namaPegawai);
        st.setString(3, email);
        st.setString(4, jenisKelamin);
        st.setString(5, jabatan);
        st.setString(6, telepon);
        st.setString(7, tanggalBergabung);

        int rowInserted = st.executeUpdate();
        if (rowInserted > 0) {
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
            resetForm();
            loadData();
            showPanel();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan data.");
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuPegawaii.class.getName()).log(Level.SEVERE, null, e);
        JOptionPane.showMessageDialog(this, "Kesalahan SQL: " + e.getMessage());
    }
}



private void dataTabel() {
    panelView.setVisible(false);
    panelAdd.setVisible(true);

    int row = tablePegawai.getSelectedRow();
    if (row == -1) return; // Tidak ada baris dipilih

    jLabel5.setText("Perbarui Data Pegawai");

    txtId.setEnabled(false);

    txtId.setText(tablePegawai.getValueAt(row, 0).toString());
    txtNama.setText(tablePegawai.getValueAt(row, 1).toString());
    txtEmail.setText(tablePegawai.getValueAt(row, 2).toString());
    
    String jenisKelamin = tablePegawai.getValueAt(row, 3).toString();
    if (jenisKelamin.equalsIgnoreCase("Laki-Laki")) {
        rb_Laki.setSelected(true);
    } else if (jenisKelamin.equalsIgnoreCase("Perempuan")) {
        rb_Perempuan.setSelected(true);
    }

    cboJabatan.setSelectedItem(tablePegawai.getValueAt(row, 4).toString());
    txtTelepon.setText(tablePegawai.getValueAt(row, 5).toString());

    try {
        java.util.Date tanggal = new SimpleDateFormat("yyyy-MM-dd").parse(tablePegawai.getValueAt(row, 6).toString());
        dateTanggal.setDate(tanggal);
    } catch (Exception e) {
        e.printStackTrace();
    }
}

    private void updateData() {
    String idPegawai = txtId.getText().trim(); // gunakan ID yang sudah ada
    String namaPegawai = txtNama.getText().trim();
    String email = txtEmail.getText().trim();
    String jenisKelamin = rb_Laki.isSelected() ? "Laki-Laki" : (rb_Perempuan.isSelected() ? "Perempuan" : "");
    String jabatan = cboJabatan.getSelectedItem() != null ? cboJabatan.getSelectedItem().toString().trim() : "";
    String telepon = txtTelepon.getText().trim();

    java.util.Date tanggal = dateTanggal.getDate();
    if (tanggal == null) {
        JOptionPane.showMessageDialog(this, "Tanggal bergabung belum dipilih.");
        return;
    }

    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    String tanggalBergabung = sdf.format(tanggal);

    if (namaPegawai.isEmpty() || email.isEmpty() || jenisKelamin.isEmpty() ||
        jabatan.isEmpty() || telepon.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Validasi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    String sql = "UPDATE pegawaii SET nama = ?, email = ?, jenis_kelamin = ?, jabatan = ?, telepon = ?, tanggal_bergabung = ? WHERE id_pegawai = ?";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setString(1, namaPegawai);
        st.setString(2, email);
        st.setString(3, jenisKelamin);
        st.setString(4, jabatan);
        st.setString(5, telepon);
        st.setString(6, tanggalBergabung);
        st.setString(7, idPegawai);

        int rowUpdate = st.executeUpdate();
        if (rowUpdate > 0) {
            JOptionPane.showMessageDialog(this, "Data berhasil diperbarui.");
            resetForm();
            loadData();
            showPanel();
        } else {
            JOptionPane.showMessageDialog(this, "Data gagal diperbarui.");
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuPegawaii.class.getName()).log(Level.SEVERE, null, e);
    }
}



    private void deleteData() {
    int selectedRow = tablePegawai.getSelectedRow();
    
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Pilih dulu data yang ingin dihapus!");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this,
        "Apakah yakin ingin menghapus data ini?",
        "Konfirmasi Hapus Data",
        JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        String id = tablePegawai.getValueAt(selectedRow, 0).toString();
        try {
            String sql = "DELETE FROM pegawai WHERE id_pegawai=?";
            try (PreparedStatement st = conn.prepareStatement(sql)) {
                st.setString(1, id);
                int rowDeleted = st.executeUpdate();
                if (rowDeleted > 0) {
                    JOptionPane.showMessageDialog(this, "Data Berhasil Dihapus");
                    
                } else {
                    JOptionPane.showMessageDialog(this, "Data Gagal Dihapus");
                }
            }
        } catch (SQLException e) {
            Logger.getLogger(MenuPegawaii.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage());
        }
    }
     resetForm();
     loadData();
     showPanel();
    
    }

    private void searchData() {
    String kataKunci = txtSerch.getText().trim(); // gunakan nama variabel konsisten

    DefaultTableModel model = (DefaultTableModel) tablePegawai.getModel();
    model.setRowCount(0); // hapus baris sebelumnya

    String sql = "SELECT * FROM pegawaii WHERE id_pegawai LIKE ? OR nama LIKE ? OR email LIKE ?";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setString(1, "%" + kataKunci + "%");
        st.setString(2, "%" + kataKunci + "%");
        st.setString(3, "%" + kataKunci + "%");

        ResultSet rs = st.executeQuery();

        while (rs.next()) {
            String idPegawai     = rs.getString("id_pegawai");
            String namaPegawai   = rs.getString("nama");
            String email         = rs.getString("email");
            String jenisKelamin  = rs.getString("jenis_kelamin");
            String jabatan       = rs.getString("jabatan");
            String tglBergabung  = rs.getString("tanggal_bergabung"); // nama kolom konsisten

            Object[] rowData = {
                idPegawai,
                namaPegawai,
                email,
                jenisKelamin,
                jabatan,
                tglBergabung,
            };

            model.addRow(rowData);
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuPegawaii.class.getName()).log(Level.SEVERE, null, e);
    }
}
 }