package View.Master;

import com.mysql.cj.protocol.Resultset;
import Config.Database;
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


public final class MenuPerangkat extends javax.swing.JPanel {
  
    private final Connection conn;
    public MenuPerangkat() {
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
        jScrollPane2 = new javax.swing.JScrollPane();
        tablePerangkat = new Castom.JTable_Custom();
        txtSerch = new Castom.JtextCustom();
        panelAdd = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        cboJenis = new javax.swing.JComboBox<>();
        jLabel17 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jdatePembelian = new com.toedter.calendar.JDateChooser();
        btnSave = new Castom.JButtonCustom();
        btnCancel2 = new Castom.JButtonCustom();
        txtId = new Castom.JtextCustom();
        txtNama = new Castom.JtextCustom();
        txtModel = new Castom.JtextCustom();
        txtSn = new Castom.JtextCustom();
        jLabel19 = new javax.swing.JLabel();
        txtMerek = new Castom.JtextCustom();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        cboKondisi = new javax.swing.JComboBox<>();
        jLabel12 = new javax.swing.JLabel();
        cboStatus = new javax.swing.JComboBox<>();

        setLayout(new java.awt.CardLayout());

        panelMain.setBackground(new java.awt.Color(255, 255, 255));
        panelMain.setPreferredSize(new java.awt.Dimension(1784, 889));
        panelMain.setLayout(new java.awt.CardLayout());

        panelView.setBackground(new java.awt.Color(255, 255, 255));
        panelView.setPreferredSize(new java.awt.Dimension(1784, 889));

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setText("Data Perangkat");

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Master Data > Perangkat");

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/perangkatit.png"))); // NOI18N

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/perangkatit.png"))); // NOI18N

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

        tablePerangkat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablePerangkatMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tablePerangkat);

        txtSerch.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txtSerch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtSerchKeyTyped(evt);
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
                        .addComponent(txtSerch, javax.swing.GroupLayout.PREFERRED_SIZE, 408, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1140, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(37, Short.MAX_VALUE))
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
                    .addComponent(txtSerch, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 700, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelMain.add(panelView, "card2");

        panelAdd.setBackground(new java.awt.Color(255, 255, 255));
        panelAdd.setPreferredSize(new java.awt.Dimension(1784, 889));

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("Tambah Data Perangkat");

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 102, 102));
        jLabel6.setText("Master Data > Perangkat");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/perangkatit.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/perangkatit.png"))); // NOI18N

        jLabel9.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(102, 102, 102));
        jLabel9.setText("ID Perangkat");

        jLabel16.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(102, 102, 102));
        jLabel16.setText("Nama Perangkat");

        jLabel11.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(102, 102, 102));
        jLabel11.setText("Kondisi");

        cboJenis.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Laptop", "Printer", "Switch", "Monitor", "LAN", "Router", "Server" }));

        jLabel17.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(102, 102, 102));
        jLabel17.setText("Jenis Perangkat");

        jLabel15.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(102, 102, 102));
        jLabel15.setText("Tanggal Pembelian");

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

        txtId.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txtId.setSelectionColor(new java.awt.Color(245, 245, 255));

        txtNama.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txtNama.setSelectionColor(new java.awt.Color(245, 245, 255));

        txtModel.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txtModel.setSelectionColor(new java.awt.Color(245, 245, 255));

        txtSn.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txtSn.setSelectionColor(new java.awt.Color(245, 245, 255));

        jLabel19.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(102, 102, 102));
        jLabel19.setText("Merek");

        txtMerek.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txtMerek.setSelectionColor(new java.awt.Color(245, 245, 255));

        jLabel20.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(102, 102, 102));
        jLabel20.setText("Model");

        jLabel21.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(102, 102, 102));
        jLabel21.setText("Serial Number");

        cboKondisi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Baru", "Bekas", "Rusak" }));

        jLabel12.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(102, 102, 102));
        jLabel12.setText("Status");

        cboStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tersedia", "Dipinjam", "Rusak" }));

        javax.swing.GroupLayout panelAddLayout = new javax.swing.GroupLayout(panelAdd);
        panelAdd.setLayout(panelAddLayout);
        panelAddLayout.setHorizontalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel20)
                    .addComponent(txtModel, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(btnCancel2, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(panelAddLayout.createSequentialGroup()
                            .addComponent(jLabel8)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(jLabel5)
                            .addGap(623, 623, 623)
                            .addComponent(jLabel7)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(panelAddLayout.createSequentialGroup()
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(cboJenis, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel17)
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel9)
                                    .addComponent(txtNama, javax.swing.GroupLayout.DEFAULT_SIZE, 520, Short.MAX_VALUE)
                                    .addComponent(txtMerek, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtId, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addComponent(jLabel16)
                                .addComponent(jLabel19))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(panelAddLayout.createSequentialGroup()
                                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel21)
                                        .addComponent(jdatePembelian, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel15)
                                        .addComponent(cboKondisi, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel11)
                                        .addComponent(cboStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel12))
                                    .addGap(120, 120, 120))
                                .addComponent(txtSn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                .addContainerGap(48, Short.MAX_VALUE))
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
                        .addGap(30, 30, 30)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCancel2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(jLabel6))))
                .addGap(25, 25, 25)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addGap(10, 10, 10)
                        .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(jLabel16)
                        .addGap(10, 10, 10)
                        .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(jLabel17)
                        .addGap(10, 10, 10)
                        .addComponent(cboJenis, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(jLabel19)
                        .addGap(10, 10, 10)
                        .addComponent(txtMerek, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createSequentialGroup()
                            .addComponent(jLabel21)
                            .addGap(10, 10, 10)
                            .addComponent(txtSn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(15, 15, 15)
                            .addComponent(jLabel15)
                            .addGap(10, 10, 10)
                            .addComponent(jdatePembelian, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(15, 15, 15)
                            .addComponent(jLabel11)
                            .addGap(6, 6, 6)
                            .addComponent(cboKondisi, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(89, 89, 89))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createSequentialGroup()
                            .addComponent(jLabel12)
                            .addGap(6, 6, 6)
                            .addComponent(cboStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(15, 15, 15)
                .addComponent(jLabel20)
                .addGap(10, 10, 10)
                .addComponent(txtModel, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(316, 316, 316))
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
       
       txtId.setText(setIdPerangkat());  
   if (btnTambah.getText().equals("UBAH")) {
       dataTabel();
       btnSave.setText("PERBARUI");
    }

    }//GEN-LAST:event_btnTambahActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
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

    private void tablePerangkatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablePerangkatMouseClicked
        if(btnTambah.getText().equals("TAMBAH")){
            btnTambah.setText("UBAH");
            btnHapus.setVisible(true);
            btnCancel1.setVisible(true);
        }
        
    }//GEN-LAST:event_tablePerangkatMouseClicked

    private void txtSerchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSerchKeyTyped
      searchData();
    }//GEN-LAST:event_txtSerchKeyTyped


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Castom.JButtonCustom btnCancel1;
    private Castom.JButtonCustom btnCancel2;
    private Castom.JButtonCustom btnHapus;
    private Castom.JButtonCustom btnSave;
    private Castom.JButtonCustom btnTambah;
    private javax.swing.JComboBox<String> cboJenis;
    private javax.swing.JComboBox<String> cboKondisi;
    private javax.swing.JComboBox<String> cboStatus;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane2;
    private com.toedter.calendar.JDateChooser jdatePembelian;
    private javax.swing.JPanel panelAdd;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel panelView;
    private javax.swing.ButtonGroup rbKelamin;
    private Castom.JTable_Custom tablePerangkat;
    private Castom.JtextCustom txtId;
    private Castom.JtextCustom txtMerek;
    private Castom.JtextCustom txtModel;
    private Castom.JtextCustom txtNama;
    private Castom.JtextCustom txtSerch;
    private Castom.JtextCustom txtSn;
    // End of variables declaration//GEN-END:variables

   private void loadData() {
    getData((DefaultTableModel) tablePerangkat.getModel());
    btnHapus.setVisible(false);
    btnCancel1.setVisible(false);
}
    
    private void showPanel(){
        panelMain.removeAll();
        panelMain.add(new MenuPerangkat());
        panelMain.repaint();
        panelMain.revalidate();
        
    }
    
    public void Nonaktif(){
        txtId.setEnabled(false);
    }
    
    
  private void resetForm() {
    txtId.setText("");
    txtNama.setText("");
    cboJenis.setSelectedIndex(-1); 
    txtMerek.setText("");
    txtModel.setText("");
    txtSn.setText("");
    jdatePembelian.setDate(null); 
    cboKondisi.setSelectedIndex(-1);
    cboStatus.setSelectedIndex(-1);
    
    txtId.setEnabled(true); 
    jLabel5.setText("Tambah Data Perangkat");
}



  private void setTabelModel() {
    DefaultTableModel model = new DefaultTableModel();

    model.addColumn("ID");
    model.addColumn("Nama Perangkat");
    model.addColumn("Jenis Perangkat");
    model.addColumn("Merek");
    model.addColumn("Model");
    model.addColumn("Serial Number");
    model.addColumn("Tanggal Pembelian");
    model.addColumn("Kondisi");
    model.addColumn("Status");

    tablePerangkat.setModel(model);
}


  private void getData(DefaultTableModel model) {
    model.setRowCount(0); // Kosongkan isi tabel

    String sql = "SELECT * FROM perangkat";

    try (PreparedStatement st = conn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {

        while (rs.next()) {
            String id = rs.getString("id_perangkat");
            String nama = rs.getString("nama_perangkat");
            String jenisPerangkat = rs.getString("jenis_perangkat");
            String merek = rs.getString("merek");
            String modelPerangkat = rs.getString("model");
            String serialNumber = rs.getString("serial_number");
            Date tanggalPembelian = rs.getDate("tanggal_pembelian");
            String kondisi = rs.getString("kondisi");
            String status = rs.getString("status");

            Object[] rowData = {
                id, nama, jenisPerangkat, merek, modelPerangkat, serialNumber, tanggalPembelian, kondisi, status
            };

            model.addRow(rowData);
        }

    } catch (SQLException e) {
        Logger.getLogger(MenuPerangkat.class.getName()).log(Level.SEVERE, null, e);
    }
}




   private String setIdPerangkat() {
    String urutan = "";
    Date now = new Date();
    SimpleDateFormat sdf = new SimpleDateFormat("yyMM");
    String bulanTahun = sdf.format(now); // Misalnya: 2506

    String sql = "SELECT RIGHT(id_perangkat, 3) AS nomor " +
                 "FROM perangkat " +
                 "WHERE id_perangkat LIKE ? " +
                 "ORDER BY id_perangkat DESC LIMIT 1";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setString(1, "PKT" + bulanTahun + "%");

        ResultSet rs = st.executeQuery();
        if (rs.next()) {
            int nomor = Integer.parseInt(rs.getString("nomor")) + 1;
            urutan = "PKT" + bulanTahun + String.format("%03d", nomor);
        } else {
            urutan = "PKT" + bulanTahun + "001";
        }

    } catch (SQLException e) {
        Logger.getLogger(MenuPerangkat.class.getName()).log(Level.SEVERE, null, e);
    }

    return urutan;
}


private void insertData() {
    String idPerangkat = setIdPerangkat(); // Auto-generate ID
    String namaPerangkat = txtNama.getText();
    String jenis = cboJenis.getSelectedItem() != null ? cboJenis.getSelectedItem().toString() : "";
    String merek = txtMerek.getText();
    String model = txtModel.getText();
    String serialNumber = txtSn.getText();
    String kondisi = cboKondisi.getSelectedItem() != null ? cboKondisi.getSelectedItem().toString() : "";
    String status = cboStatus.getSelectedItem() != null ? cboStatus.getSelectedItem().toString() : "";
    
    // Format tanggal
    java.util.Date tanggalBeli = jdatePembelian.getDate();
    if (tanggalBeli == null) {
        JOptionPane.showMessageDialog(this, "Tanggal pembelian harus diisi!", "Validasi", JOptionPane.ERROR_MESSAGE);
        return;
    }
    java.sql.Date tglPembelian = new java.sql.Date(tanggalBeli.getTime());

    // Validasi input
    if (namaPerangkat.isEmpty() || jenis.isEmpty() || merek.isEmpty() || model.isEmpty() || serialNumber.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Validasi", JOptionPane.ERROR_MESSAGE);
        return;
    }

  
    String sql = "INSERT INTO perangkat (id_perangkat, nama_perangkat, jenis_perangkat, merek, model, serial_number, tanggal_pembelian, kondisi, status) "
               + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setString(1, idPerangkat);
        st.setString(2, namaPerangkat);
        st.setString(3, jenis);
        st.setString(4, merek);
        st.setString(5, model);
        st.setString(6, serialNumber);
        st.setDate(7, tglPembelian);
        st.setString(8, kondisi);
        st.setString(9, status);

        int rowInserted = st.executeUpdate();

        if (rowInserted > 0) {
            JOptionPane.showMessageDialog(this, "Data perangkat berhasil disimpan!");
            resetForm();
            loadData();
            showPanel();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambahkan data perangkat.");
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuPerangkat.class.getName()).log(Level.SEVERE, null, e);
    }
}



private void dataTabel() {
    panelView.setVisible(false);
    panelAdd.setVisible(true);

    int row = tablePerangkat.getSelectedRow();
    if (row == -1) return; // Tidak ada baris dipilih

    jLabel5.setText("Perbarui Data Perangkat");
    txtId.setEnabled(false);

    // Ambil data dari tabel dan set ke komponen form
    txtId.setText(tablePerangkat.getValueAt(row, 0).toString());
    txtNama.setText(tablePerangkat.getValueAt(row, 1).toString()); 
    cboJenis.setSelectedItem(tablePerangkat.getValueAt(row, 2).toString()); 
    txtMerek.setText(tablePerangkat.getValueAt(row, 3).toString()); 
    txtModel.setText(tablePerangkat.getValueAt(row, 4).toString()); 
    txtSn.setText(tablePerangkat.getValueAt(row, 5).toString()); 

    
    try {
        String tgl = tablePerangkat.getValueAt(row, 6).toString(); 
        java.util.Date date = new SimpleDateFormat("yyyy-MM-dd").parse(tgl);
        jdatePembelian.setDate(date);
    } catch (ParseException e) {
        e.printStackTrace();
    }

    cboKondisi.setSelectedItem(tablePerangkat.getValueAt(row, 7).toString()); 
    cboStatus.setSelectedItem(tablePerangkat.getValueAt(row, 8).toString()); 
}

    private void updateData() {
    String idPerangkat = txtId.getText();
    String namaPerangkat = txtNama.getText();
    String jenis = cboJenis.getSelectedItem().toString();
    String merek = txtMerek.getText();
    String model = txtModel.getText();
    String serialNumber = txtSn.getText();
    String kondisi = cboKondisi.getSelectedItem().toString();
    String status = cboStatus.getSelectedItem().toString();
    java.util.Date tanggalBeli = jdatePembelian.getDate();
    
    if (tanggalBeli == null) {
        JOptionPane.showMessageDialog(this, "Tanggal pembelian harus diisi!");
        return;
    }
    java.sql.Date tglPembelian = new java.sql.Date(tanggalBeli.getTime());

    String sql = "UPDATE perangkat SET nama_perangkat=?, jenis_perangkat=?, merek=?, model=?, serial_number=?, tanggal_pembelian=?, kondisi=?, status=? WHERE id_perangkat=?";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setString(1, namaPerangkat);
        st.setString(2, jenis);
        st.setString(3, merek);
        st.setString(4, model);
        st.setString(5, serialNumber);
        st.setDate(6, tglPembelian);
        st.setString(7, kondisi);
        st.setString(8, status);
        st.setString(9, idPerangkat);

        int updated = st.executeUpdate();
        if (updated > 0) {
            JOptionPane.showMessageDialog(this, "Data perangkat berhasil diperbarui!");
            resetForm();
            loadData();
            showPanel();
        } else {
            JOptionPane.showMessageDialog(this, "Gagal memperbarui data perangkat.");
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuPerangkat.class.getName()).log(Level.SEVERE, null, e);
    }
}



   private void deleteData() {
    int selectedRow = tablePerangkat.getSelectedRow();
    
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Pilih dulu data yang ingin dihapus!");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this,
        "Apakah yakin ingin menghapus data ini?",
        "Konfirmasi Hapus Data",
        JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        String id = tablePerangkat.getValueAt(selectedRow, 0).toString();
        try {
            String sql = "DELETE FROM perangkat WHERE id_perangkat=?";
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
            Logger.getLogger(MenuPerangkat.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage());
        }
    }
     resetForm();
     loadData();
     showPanel();
    
    }

    private void searchData() {
    String kataKunci = txtSerch.getText();

    DefaultTableModel model = (DefaultTableModel) tablePerangkat.getModel();
    model.setRowCount(0); // hapus baris sebelumnya

    try {
        String sql = "SELECT * FROM perangkat WHERE id_perangkat LIKE ? OR nama_perangkat LIKE ? OR jenis_perangkat LIKE ?";
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, "%" + kataKunci + "%");
            st.setString(2, "%" + kataKunci + "%");
            st.setString(3, "%" + kataKunci + "%");

            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                String idPerangkat       = rs.getString("id_perangkat");
                String namaPerangkat     = rs.getString("nama_perangkat");
                String jenis        = rs.getString("jenis_perangkat");
                String merek        = rs.getString("merek");
                String modell           = rs.getString("model");
                String serialNumber          = rs.getString("serial_number");
                String tglPembelian          = rs.getString("tanggal_pembelian");
                String kondisi         = rs.getString("kondisi");
                String status         = rs.getString("status");
                

                Object[] rowData = {
                    idPerangkat,
                    namaPerangkat,
                    jenis,
                    merek,
                    modell,
                    serialNumber,
                    tglPembelian,
                    kondisi,
                    status
                    
                };

                model.addRow(rowData);
            }
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuPerangkat.class.getName()).log(Level.SEVERE, null, e);
    }
}
 }