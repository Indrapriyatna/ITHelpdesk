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


public final class MenuIncident extends javax.swing.JPanel {
  
    private final Connection conn;
    
    String idIncident, namaIncident, deskripsi, prioritas, statusIncident, createdAt, idUser, idPegawai ;
    
    public MenuIncident() {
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
        tableIncident = new Castom.JTable_Custom();
        txtSerch = new Castom.JtextCustom();
        panelAdd = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        cboIncident = new javax.swing.JComboBox<>();
        jLabel17 = new javax.swing.JLabel();
        btnSave = new Castom.JButtonCustom();
        btnCancel2 = new Castom.JButtonCustom();
        txtIdincident = new Castom.JtextCustom();
        cboPrioritas = new javax.swing.JComboBox<>();
        jLabel19 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtDeskripsi = new javax.swing.JTextArea();

        setLayout(new java.awt.CardLayout());

        panelMain.setBackground(new java.awt.Color(255, 255, 255));
        panelMain.setPreferredSize(new java.awt.Dimension(1784, 889));
        panelMain.setLayout(new java.awt.CardLayout());

        panelView.setBackground(new java.awt.Color(255, 255, 255));
        panelView.setPreferredSize(new java.awt.Dimension(1784, 889));

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setText("Data Incident");

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Master Data > Incident");

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/kategori.png"))); // NOI18N

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/kategori.png"))); // NOI18N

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

        tableIncident.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableIncidentMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tableIncident);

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
                .addContainerGap(614, Short.MAX_VALUE))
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
        jLabel5.setText("Tambah Data Incident");

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 102, 102));
        jLabel6.setText("Master Data > Incident");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/kategori.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/kategori.png"))); // NOI18N

        jLabel9.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(102, 102, 102));
        jLabel9.setText("ID Incident");

        jLabel16.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(102, 102, 102));
        jLabel16.setText("Nama Incident");

        cboIncident.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Perangkat Keras", "Perangkat Lunak", "Jaringan", "Lainnya" }));

        jLabel17.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(102, 102, 102));
        jLabel17.setText("Deskripsi");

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

        txtIdincident.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txtIdincident.setSelectionColor(new java.awt.Color(245, 245, 255));

        cboPrioritas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "P1 - Urgent", "P2 - High", "P3 - Medium", "P4 - Low" }));

        jLabel19.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(102, 102, 102));
        jLabel19.setText("Prioritas");

        txtDeskripsi.setColumns(20);
        txtDeskripsi.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        txtDeskripsi.setRows(5);
        txtDeskripsi.setSelectedTextColor(new java.awt.Color(0, 0, 0));
        txtDeskripsi.setSelectionColor(new java.awt.Color(245, 245, 255));
        jScrollPane3.setViewportView(txtDeskripsi);

        javax.swing.GroupLayout panelAddLayout = new javax.swing.GroupLayout(panelAdd);
        panelAdd.setLayout(panelAddLayout);
        panelAddLayout.setHorizontalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel17)
                            .addComponent(jLabel16)
                            .addComponent(jLabel9)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addComponent(btnCancel2, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(cboPrioritas, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cboIncident, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(panelAddLayout.createSequentialGroup()
                                            .addComponent(jLabel8)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                            .addComponent(jLabel5)
                                            .addGap(623, 623, 623)
                                            .addComponent(jLabel7))
                                        .addComponent(txtIdincident, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jLabel19))
                                .addGap(18, 18, 18)
                                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 10, Short.MAX_VALUE))))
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
                            .addComponent(btnCancel2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(25, 25, 25)
                        .addComponent(jLabel9))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(jLabel6))))
                .addGap(10, 10, 10)
                .addComponent(txtIdincident, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(jLabel16)
                .addGap(10, 10, 10)
                .addComponent(cboIncident, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(jLabel17)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel19)
                .addGap(10, 10, 10)
                .addComponent(cboPrioritas, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(323, Short.MAX_VALUE))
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
       
        txtIdincident.setText(setIdIncident()); 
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

    private void tableIncidentMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableIncidentMouseClicked
        if(btnTambah.getText().equals("TAMBAH")){
            btnTambah.setText("UBAH");
            btnHapus.setVisible(true);
            btnCancel1.setVisible(true);
        }
        
    }//GEN-LAST:event_tableIncidentMouseClicked

    private void txtSerchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSerchKeyTyped
      searchData();
    }//GEN-LAST:event_txtSerchKeyTyped


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Castom.JButtonCustom btnCancel1;
    private Castom.JButtonCustom btnCancel2;
    private Castom.JButtonCustom btnHapus;
    private Castom.JButtonCustom btnSave;
    private Castom.JButtonCustom btnTambah;
    private javax.swing.JComboBox<String> cboIncident;
    private javax.swing.JComboBox<String> cboPrioritas;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel19;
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
    private javax.swing.JPanel panelAdd;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel panelView;
    private javax.swing.ButtonGroup rbKelamin;
    private Castom.JTable_Custom tableIncident;
    private javax.swing.JTextArea txtDeskripsi;
    private Castom.JtextCustom txtIdincident;
    private Castom.JtextCustom txtSerch;
    // End of variables declaration//GEN-END:variables

   private void loadData() {
    getData((DefaultTableModel) tableIncident.getModel());
    btnHapus.setVisible(false);
    btnCancel1.setVisible(false);
    
    namaIncident = cboIncident.getSelectedItem().toString();
    deskripsi = txtDeskripsi.getText().trim();
    prioritas = cboPrioritas.getSelectedItem().toString();
    statusIncident = null;
    createdAt = null;
    idUser = null;
    idPegawai = null;
}

    
    private void showPanel(){
        panelMain.removeAll();
        panelMain.add(new MenuIncident());
        panelMain.repaint();
        panelMain.revalidate();
        
    }
    
    public void Nonaktif(){
        txtIdincident.setEnabled(false);
    }
    
    
 private void resetForm() {
    txtIdincident.setText(setIdIncident());
    txtIdincident.setEnabled(false);

    
    cboIncident.setSelectedIndex(0);
    txtDeskripsi.setText("");
    cboPrioritas.setSelectedIndex(0);
}



   private void setTabelModel() {
    DefaultTableModel model = new DefaultTableModel();
    
    model.addColumn("ID Incident");
    model.addColumn("Nama Incident");
    model.addColumn("Deskripsi");
    model.addColumn("Prioritas");
    model.addColumn("Status");
    model.addColumn("Created At");
    model.addColumn("ID User");
    model.addColumn("ID Pegawai");

    tableIncident.setModel(model);
}



  private void getData(DefaultTableModel model) {
    model.setRowCount(0);

    String sql = "SELECT * FROM incident ORDER BY id_incident ASC";

    try (PreparedStatement st = conn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {

        while (rs.next()) {
            Object[] rowData = {
                rs.getString("id_incident"),
                rs.getString("nama_incident"),
                rs.getString("deskripsi"),
                rs.getString("prioritas"),
                rs.getString("status_incident"),
                rs.getString("created_at"),
                rs.getString("id_user"),
                rs.getString("id_pegawai")
            };

            model.addRow(rowData);
        }

    } catch (SQLException e) {
        Logger.getLogger(MenuIncident.class.getName()).log(Level.SEVERE, null, e);
        JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage());
    }
}





   private String setIdIncident() {
    String urutan = "";
    Date now = new Date();
    SimpleDateFormat sdf = new SimpleDateFormat("yyMM");
    String bulanTahun = sdf.format(now); // contoh: 2506

    String sql = "SELECT RIGHT(id_incident, 3) AS nomor "
               + "FROM incident "
               + "WHERE id_incident LIKE ? "
               + "ORDER BY id_incident DESC LIMIT 1";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setString(1, "INC" + bulanTahun + "%");

        ResultSet rs = st.executeQuery();
        if (rs.next()) {
            int nomor = Integer.parseInt(rs.getString("nomor")) + 1;
            urutan = "INC" + bulanTahun + String.format("%03d", nomor);
        } else {
            urutan = "INC" + bulanTahun + "001";
        }

    } catch (SQLException e) {
        Logger.getLogger(MenuIncident.class.getName()).log(Level.SEVERE, null, e);
    }

    return urutan;
}



private void insertData() {

    String idIncident = setIdIncident();
    String namaIncident = cboIncident.getSelectedItem().toString();
    String deskripsi = txtDeskripsi.getText().trim();
    String prioritas = cboPrioritas.getSelectedItem().toString();
   
    if (deskripsi.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Deskripsi tidak boleh kosong!");
        return;
    }
            
   try {
        String sql = "INSERT INTO incident "
                + "(id_incident, nama_incident, deskripsi, prioritas, status_incident, created_at, id_user, id_pegawai) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement p = conn.prepareStatement(sql);

        p.setString(1, idIncident);
        p.setString(2, namaIncident);
        p.setString(3, deskripsi);
        p.setString(4, prioritas);

        p.executeUpdate();

        JOptionPane.showMessageDialog(null, "Data berhasil disimpan");

        resetForm();
        loadData();
        showPanel();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + e.getMessage());
        e.printStackTrace();
    }
}



private void dataTabel() {
    try {
        panelView.setVisible(false);
        panelAdd.setVisible(true);

        int row = tableIncident.getSelectedRow();
        if (row == -1) return;

        jLabel5.setText("Perbarui Data Incident");

     
        txtIdincident.setEnabled(false);

        
        txtIdincident.setText(tableIncident.getValueAt(row, 0).toString());          // id_incident
        cboIncident.setSelectedItem(tableIncident.getValueAt(row, 1));       // nama_incident
        txtDeskripsi.setText(tableIncident.getValueAt(row, 2).toString());   // deskripsi
        cboPrioritas.setSelectedItem(tableIncident.getValueAt(row, 3));      // prioritas

    } catch (Exception e) {
        e.printStackTrace();
    }
}


    private void updateData() {
    int row = tableIncident.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Pilih data yang akan diperbarui!");
        return;
    }

    try {
        String sql = "UPDATE incident SET "
                + "nama_incident=?, "
                + "deskripsi=?, "
                + "prioritas=?, "
                + "status_incident=?, "
                + "WHERE id_incident=?";

        PreparedStatement st = conn.prepareStatement(sql);

        st.setString(1, cboIncident.getSelectedItem().toString());
        st.setString(2, txtDeskripsi.getText());
        st.setString(3, cboPrioritas.getSelectedItem().toString());
        st.setString(8, txtIdincident.getText());   // ID sebagai WHERE

        int updated = st.executeUpdate();

        if (updated > 0) {
            JOptionPane.showMessageDialog(this, "Data Incident berhasil diperbarui!");
        } else {
            JOptionPane.showMessageDialog(this, "Data Incident gagal diperbarui!");
        }

        st.close();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage());
        e.printStackTrace();
    }

    resetForm();
    loadData();
    showPanel();
}




    private void deleteData() {
    int selectedRow = tableIncident.getSelectedRow();
    
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Pilih dulu data yang ingin dihapus!");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this,
        "Apakah yakin ingin menghapus data ini?",
        "Konfirmasi Hapus Data",
        JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        String id = tableIncident.getValueAt(selectedRow, 0).toString();
        try {
            String sql = "DELETE FROM incident WHERE id_incident = ?";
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
            Logger.getLogger(MenuIncident.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage());
        }
    }
     resetForm();
     loadData();
     showPanel();
    
    }

   private void searchData() {
    String kataKunci = txtSerch.getText().trim();

    DefaultTableModel model = (DefaultTableModel) tableIncident.getModel();
    model.setRowCount(0); 

    String sql = "SELECT * FROM incident " +
                 "WHERE id_incident LIKE ? " +
                 "   OR nama_incident LIKE ? " +
                 "   OR deskripsi LIKE ? " +
                 "   OR prioritas LIKE ? " +
                 "   OR status_incident LIKE ?";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        String pattern = "%" + kataKunci + "%";
        
        for (int i = 1; i <= 5; i++) {
            st.setString(i, pattern);
        }

        ResultSet rs = st.executeQuery();
        while (rs.next()) {
            Object[] rowData = {
                rs.getString("id_incident"),
                rs.getString("nama_incident"),
                rs.getString("deskripsi"),        
                rs.getString("prioritas"),
                rs.getString("status_incident"),
                rs.getString("created_at"),
                rs.getString("id_user"),
                rs.getString("id_pegawai")        
            };
            model.addRow(rowData);
        }

       
        if (model.getRowCount() == 0 && !kataKunci.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Data tidak ditemukan untuk kata kunci: \"" + kataKunci + "\"",
                "Hasil Pencarian", JOptionPane.INFORMATION_MESSAGE);
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
            "Gagal melakukan pencarian!\n" + e.getMessage(),
            "Error Database", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace(); 
    }
}
 }