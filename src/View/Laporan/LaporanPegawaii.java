package View.Laporan;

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
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;


public final class LaporanPegawaii extends javax.swing.JPanel {
  
    private final Connection conn;
    public LaporanPegawaii() {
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
        btnPrint = new Castom.JButtonCustom();
        txtSerch = new Castom.JtextCustom();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablePegawai = new Castom.JTable_Custom();

        setLayout(new java.awt.CardLayout());

        panelMain.setBackground(new java.awt.Color(255, 255, 255));
        panelMain.setPreferredSize(new java.awt.Dimension(1784, 889));
        panelMain.setLayout(new java.awt.CardLayout());

        panelView.setBackground(new java.awt.Color(255, 255, 255));
        panelView.setPreferredSize(new java.awt.Dimension(1784, 889));

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setText("Laporan Pegawai");

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Master Data > Pegawai");

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/pegawaii.png"))); // NOI18N

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/pegawaii.png"))); // NOI18N

        btnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/printer.png"))); // NOI18N
        btnPrint.setText("PRINT");
        btnPrint.setFillClick(new java.awt.Color(102, 204, 255));
        btnPrint.setFillOriginal(new java.awt.Color(51, 102, 255));
        btnPrint.setFillOver(new java.awt.Color(0, 153, 0));
        btnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrintActionPerformed(evt);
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
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addComponent(btnPrint, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtSerch, javax.swing.GroupLayout.PREFERRED_SIZE, 603, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 1510, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(21, Short.MAX_VALUE))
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
                    .addComponent(btnPrint, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSerch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 724, Short.MAX_VALUE)
                .addContainerGap())
        );

        panelMain.add(panelView, "card2");

        add(panelMain, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchActionPerformed

    private void btnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrintActionPerformed
           showPanel();
           loadData();
                cetakLaporan();   
    }//GEN-LAST:event_btnPrintActionPerformed

    private void tableKategoriMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableKategoriMouseClicked

        
        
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

    private void tablePegawaiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablePegawaiMouseClicked
      

    
    }//GEN-LAST:event_tablePegawaiMouseClicked

    private void txtSerchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSerchKeyTyped
        searchData();
    }//GEN-LAST:event_txtSerchKeyTyped


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Castom.JButtonCustom btnPrint;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel panelView;
    private javax.swing.ButtonGroup rbKelamin;
    private Castom.JTable_Custom tablePegawai;
    private Castom.JtextCustom txtSerch;
    // End of variables declaration//GEN-END:variables

   private void loadData() {
    getData((DefaultTableModel) tablePegawai.getModel());
 
}
    
    private void showPanel(){
        panelMain.removeAll();
        panelMain.add(new LaporanPegawaii());
        panelMain.repaint();
        panelMain.revalidate();
        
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
        Logger.getLogger(LaporanPegawaii.class.getName()).log(Level.SEVERE, null, e);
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
        Logger.getLogger(LaporanPegawaii.class.getName()).log(Level.SEVERE, null, e);
    }

    return urutan;
}


    
       private void cetakLaporan(){
        try {
            String reportPath = "src/Report/LaporanPegawai.jasper";
            
            HashMap<String, Object> parameters = new HashMap<>();
            
            JasperPrint print = JasperFillManager.fillReport(reportPath, parameters, conn);
            JasperViewer viewer = new JasperViewer(print, false);
            viewer.setExtendedState(JasperViewer.MAXIMIZED_BOTH);
            viewer.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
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
        Logger.getLogger(LaporanPegawaii.class.getName()).log(Level.SEVERE, null, e);
    }
}
 }