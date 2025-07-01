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


public final class MenuKategorii extends javax.swing.JPanel {
  
    private final Connection conn;
    public MenuKategorii() {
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
        txtSearh = new Castom.JtextCustom();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableKategori = new Castom.JTable_Custom();
        btnTambah = new Castom.JButtonCustom();
        btnHapus = new Castom.JButtonCustom();
        btnCancel1 = new Castom.JButtonCustom();
        panelAdd = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        cboPrioritas = new javax.swing.JComboBox<>();
        jLabel12 = new javax.swing.JLabel();
        cboKategori = new javax.swing.JComboBox<>();
        txtId = new Castom.JtextCustom();
        txtDeskripsi = new Castom.JtextCustom();
        txtSla1 = new Castom.JtextCustom();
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
        jLabel1.setText("Data Kategori Masalah");

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Master Data > Kategori Masalah");

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/kategori.png"))); // NOI18N

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/kategori.png"))); // NOI18N

        txtSearh.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N
        txtSearh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSearhActionPerformed(evt);
            }
        });
        txtSearh.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtSearhKeyTyped(evt);
            }
        });

        tableKategori.setModel(new javax.swing.table.DefaultTableModel(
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
        tableKategori.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableKategoriMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableKategori);

        btnTambah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/add .png"))); // NOI18N
        btnTambah.setText("TAMBAH");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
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

        javax.swing.GroupLayout panelViewLayout = new javax.swing.GroupLayout(panelView);
        panelView.setLayout(panelViewLayout);
        panelViewLayout.setHorizontalGroup(
            panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelViewLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelViewLayout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel1))
                            .addGroup(panelViewLayout.createSequentialGroup()
                                .addComponent(btnTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(40, 40, 40)
                                .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(40, 40, 40)
                                .addComponent(btnCancel1, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(panelViewLayout.createSequentialGroup()
                                .addGap(330, 330, 330)
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 282, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtSearh, javax.swing.GroupLayout.PREFERRED_SIZE, 651, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1533, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        panelViewLayout.setVerticalGroup(
            panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelViewLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1)
                    .addComponent(jLabel4))
                .addGap(26, 26, 26)
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancel1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSearh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 596, Short.MAX_VALUE)
                .addGap(31, 31, 31))
        );

        panelMain.add(panelView, "card2");

        panelAdd.setBackground(new java.awt.Color(255, 255, 255));
        panelAdd.setPreferredSize(new java.awt.Dimension(1784, 889));

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("Tambah Data Kategori Masalah");

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 102, 102));
        jLabel6.setText("Master Data > Kategori");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/kategori.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/kategori.png"))); // NOI18N

        jLabel9.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(102, 102, 102));
        jLabel9.setText("ID Kategori");

        jLabel16.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(102, 102, 102));
        jLabel16.setText("Nama Kategori");

        jLabel17.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(102, 102, 102));
        jLabel17.setText("Deskripsi");

        jLabel11.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(102, 102, 102));
        jLabel11.setText("Prioritas");

        cboPrioritas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Rendah", "Sedang", "Tinggi", "Kritis" }));

        jLabel12.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(102, 102, 102));
        jLabel12.setText("SLA");

        cboKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Perangkat Keras", "Perangkat Lunak", "Jaringan", " " }));

        txtId.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N
        txtId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdActionPerformed(evt);
            }
        });

        txtDeskripsi.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N
        txtDeskripsi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDeskripsiActionPerformed(evt);
            }
        });

        txtSla1.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N
        txtSla1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSla1ActionPerformed(evt);
            }
        });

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
                .addGap(25, 25, 25)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)
                        .addComponent(btnCancel2, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(txtDeskripsi, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(cboPrioritas, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelAddLayout.createSequentialGroup()
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel9)
                                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 1069, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel16)
                                .addComponent(cboKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 1074, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel17)
                                .addComponent(jLabel11)
                                .addComponent(jLabel12)
                                .addComponent(txtSla1, javax.swing.GroupLayout.PREFERRED_SIZE, 1069, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(0, 0, Short.MAX_VALUE))
                        .addGroup(panelAddLayout.createSequentialGroup()
                            .addComponent(jLabel8)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabel5)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel7)
                            .addGap(18, 18, 18)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(484, Short.MAX_VALUE))
        );
        panelAddLayout.setVerticalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabel5)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(jLabel6)))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabel8)))
                .addGap(25, 25, 25)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancel2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel9)
                .addGap(10, 10, 10)
                .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel16)
                .addGap(10, 10, 10)
                .addComponent(cboKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22)
                .addComponent(jLabel17)
                .addGap(10, 10, 10)
                .addComponent(txtDeskripsi, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel11)
                .addGap(10, 10, 10)
                .addComponent(cboPrioritas, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel12)
                .addGap(10, 10, 10)
                .addComponent(txtSla1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(221, Short.MAX_VALUE))
        );

        panelMain.add(panelAdd, "card2");

        add(panelMain, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void txtSearhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearhActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearhActionPerformed

    private void btnCancel1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
           showPanel();
           loadData();
    }//GEN-LAST:event_btnCancelActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
        showPanel();
        loadData();
    }//GEN-LAST:event_btnBatalActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
      
        if(btnSave.getText().equals("TAMBAH"))
       {
           btnSave.setText("SIMPAN");
       }
       else if(btnSave.getText().equals("SIMPAN"))
       {
           insertData();
       }
       else if (btnSave.getText().equals("PERBARUI"))
       {
           updateData();
       }
    }//GEN-LAST:event_btnSimpanActionPerformed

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

    private void txtSla1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSla1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSla1ActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SearchingActionPerformed

    }//GEN-LAST:event_SearchingActionPerformed

    private void txtIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdActionPerformed

    private void txtDeskripsiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDeskripsiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtDeskripsiActionPerformed

    private void txtSlaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtId2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtId2ActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        if (btnSave.getText().equals("TAMBAH")) {
            btnSave.setText("SIMPAN");
        } else if (btnSave.getText().equals("SIMPAN")) {
            insertData();
        } else if (btnSave.getText().equals("PERBARUI")) {
            updateData();
        }

    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnCancel2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancel2ActionPerformed
        showPanel();
        loadData();
    }//GEN-LAST:event_btnCancel2ActionPerformed

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
                                           
    panelMain.removeAll();
    panelMain.add(panelAdd);
    panelMain.repaint();
    panelMain.revalidate();

    txtId.setText(setIDKategori());

    if (btnTambah.getText().equals("UBAH")) {
        dataTabel();
        btnSave.setText("PERBARUI");
    }
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
deleteData();
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancel1ActionPerformed
        showPanel();
        loadData();
    }//GEN-LAST:event_btnCancel1ActionPerformed

    private void txtSearhKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearhKeyTyped
        searchData();
    }//GEN-LAST:event_txtSearhKeyTyped


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Castom.JButtonCustom btnCancel1;
    private Castom.JButtonCustom btnCancel2;
    private Castom.JButtonCustom btnHapus;
    private Castom.JButtonCustom btnSave;
    private Castom.JButtonCustom btnTambah;
    private javax.swing.JComboBox<String> cboKategori;
    private javax.swing.JComboBox<String> cboPrioritas;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelAdd;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel panelView;
    private javax.swing.ButtonGroup rbKelamin;
    private Castom.JTable_Custom tableKategori;
    private Castom.JtextCustom txtDeskripsi;
    private Castom.JtextCustom txtId;
    private Castom.JtextCustom txtSearh;
    private Castom.JtextCustom txtSla1;
    // End of variables declaration//GEN-END:variables

   private void loadData() {
    getData((DefaultTableModel) tableKategori.getModel());
    btnHapus.setVisible(false);
    btnCancel1.setVisible(false);
}
    
    private void showPanel(){
        panelMain.removeAll();
        panelMain.add(new MenuKategorii());
        panelMain.repaint();
        panelMain.revalidate();
        
    }
   private void resetForm() {
    txtId.setText("");
    cboKategori.setSelectedIndex(0);
    txtDeskripsi.setText("");
    cboPrioritas.setSelectedIndex(0);
    rbKelamin.clearSelection();
}


   private void setTabelModel() {
    DefaultTableModel model = new DefaultTableModel();
    
    model.addColumn("ID");
    model.addColumn("Nama Kategori");
    model.addColumn("Deskripsi");
    model.addColumn("Prioritas");
    model.addColumn("SLA");
    model.addColumn("Creat At"); // Tambahkan kolom creat_at

    tableKategori.setModel(model);
}


  private void getData(DefaultTableModel model) {
    model.setRowCount(0);

    String sql = "SELECT * FROM kategori"; // Ambil semua kolom termasuk creat_at

    try (PreparedStatement st = conn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {

        while (rs.next()) {
            String id = rs.getString("id_kategori");
            String nama = rs.getString("nama_kategori");
            String deskripsi = rs.getString("deskripsi");
            String prioritas = rs.getString("prioritas");
            String slaJam = rs.getString("sla_jam");
            String creatAt = rs.getString("created_at");

            Object[] rowData = {
                id, nama, deskripsi, prioritas, slaJam, creatAt
            };

            model.addRow(rowData);
        }

    } catch (SQLException e) {
        Logger.getLogger(MenuKategorii.class.getName()).log(Level.SEVERE, null, e);
    }
}



   private String setIDKategori() {
    String urutan = "";
    Date now = new Date();
    SimpleDateFormat sdf = new SimpleDateFormat("yyMM");
    String bulanTahun = sdf.format(now); // Misalnya: 2506

    String sql = "SELECT RIGHT(id_kategori, 3) AS nomor " +
                 "FROM kategori " +
                 "WHERE id_kategori LIKE ? " +
                 "ORDER BY id_kategori DESC LIMIT 1";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setString(1, "KTM" + bulanTahun + "%");

        ResultSet rs = st.executeQuery();
        if (rs.next()) {
            int nomor = Integer.parseInt(rs.getString("nomor")) + 1;
            urutan = "KTM" + bulanTahun + String.format("%03d", nomor);
        } else {
            urutan = "KTM" + bulanTahun + "001";
        }

    } catch (SQLException e) {
        Logger.getLogger(MenuKategorii.class.getName()).log(Level.SEVERE, null, e);
    }

    return urutan;
}


private void insertData() {
    String idKategori = setIDKategori();

    String namaKategori = cboKategori.getSelectedItem() != null ? cboKategori.getSelectedItem().toString() : "";
    String deskripsiKategori = txtDeskripsi.getText();
    String prioritas = cboPrioritas.getSelectedItem() != null ? cboPrioritas.getSelectedItem().toString() : "";
    String slaJam = txtSla1.getText();

    if (namaKategori.isEmpty() || deskripsiKategori.isEmpty() || prioritas.isEmpty() || slaJam.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Validasi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    String sql = "INSERT INTO kategori (id_kategori, nama_kategori, deskripsi, prioritas, sla_jam) VALUES (?, ?, ?, ?, ?)";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setString(1, idKategori);
        st.setString(2, namaKategori);
        st.setString(3, deskripsiKategori);
        st.setString(4, prioritas);
        st.setString(5, slaJam);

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
        Logger.getLogger(MenuKategorii.class.getName()).log(Level.SEVERE, null, e);
    }
}







private void dataTabel() {
    panelView.setVisible(false);
    panelAdd.setVisible(true);

    int row = tableKategori.getSelectedRow();
    if (row == -1) return; // Tidak ada baris dipilih

    jLabel5.setText("Perbarui Data Kategori");

    txtId.setEnabled(false);
    

    txtId.setText(tableKategori.getValueAt(row, 0).toString());
    cboKategori.setSelectedItem(tableKategori.getValueAt(row, 1).toString());
    txtDeskripsi.setText(tableKategori.getValueAt(row, 2).toString());
    cboPrioritas.setSelectedItem(tableKategori.getValueAt(row, 3).toString());
    txtSla1.setText(tableKategori.getValueAt(row, 4).toString());
  
}





    private void updateData() {
   String idKategori = setIDKategori();

    String namaKategori = cboKategori.getSelectedItem() != null ? cboKategori.getSelectedItem().toString() : "";
    String deskripsiKategori = txtDeskripsi.getText();
    String prioritas = cboPrioritas.getSelectedItem() != null ? cboPrioritas.getSelectedItem().toString() : "";
    String slaJam = txtSla1.getText();

    if (idKategori.isEmpty() || namaKategori.isEmpty() || deskripsiKategori.isEmpty() || prioritas.isEmpty() || slaJam.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Validasi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        String sql = "UPDATE kategori SET nama_kategori = ?, deskripsi = ?, prioritas = ?, sla_jam = ? WHERE id_kategori = ?";
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, namaKategori);
            st.setString(2, deskripsiKategori);
            st.setString(3, prioritas);
            st.setString(4, slaJam);
            st.setString(5, idKategori);

            int rowUpdate = st.executeUpdate();
            if (rowUpdate > 0) {
                JOptionPane.showMessageDialog(this, "Data berhasil diperbarui.");
                resetForm();
                loadData();
                showPanel();
            } else {
                JOptionPane.showMessageDialog(this, "Data gagal diperbarui.");
            }
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuKategorii.class.getName()).log(Level.SEVERE, null, e);
    }
}


    private void deleteData() {
    int selectedRow = tableKategori.getSelectedRow();
    
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Pilih dulu data yang ingin dihapus!");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this,
        "Apakah yakin ingin menghapus data ini?",
        "Konfirmasi Hapus Data",
        JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        String id = tableKategori.getValueAt(selectedRow, 0).toString();
        try {
            String sql = "DELETE FROM kategori WHERE id_kategori=?";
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
            Logger.getLogger(MenuKategorii.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage());
        }
    }
     resetForm();
     loadData();
     showPanel();
    
    }

    private void searchData() {
    String kataKunci = txtSearh.getText();

    DefaultTableModel model = (DefaultTableModel) tableKategori.getModel();
    model.setRowCount(0); // hapus baris sebelumnya

    try {
        String sql = "SELECT * FROM kategori WHERE id_kategori LIKE ? OR nama_kategori LIKE ? OR deskripsi LIKE ?";
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, "%" + kataKunci + "%");
            st.setString(2, "%" + kataKunci + "%");
            st.setString(3, "%" + kataKunci + "%");

            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                String idKategori       = rs.getString("id_kategori");
                String namaKategori     = rs.getString("nama_kategori");
                String deskripsi        = rs.getString("deskripsi");
                String prioritas        = rs.getString("prioritas");
                String slaJam           = rs.getString("sla_jam");
                String creatAt          = rs.getString("created_at");
                

                Object[] rowData = {
                    idKategori,
                    namaKategori,
                    deskripsi,
                    prioritas,
                    slaJam,
                    creatAt,
                    
                };

                model.addRow(rowData);
            }
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuKategorii.class.getName()).log(Level.SEVERE, null, e);
    }
}



 }