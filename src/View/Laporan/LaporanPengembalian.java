package View.Laporan;

import config.Database;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;

public final class LaporanPengembalian extends javax.swing.JPanel {
    private final Connection conn;
    private String userID;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    public LaporanPengembalian(String userID) {
        initComponents();
        conn = Database.getConnection();
        this.userID = userID;
        setTabelModel();
        loadData();
        actionButton();
        setColumnWidth();
    }
        
    private void setColumnWidth() {
        TableColumnModel columnModel = tableTiket.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(10);
        columnModel.getColumn(0).setMaxWidth(50);
        columnModel.getColumn(0).setMinWidth(1);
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
        txtSearch = new Castom.JtextCustom();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableTiket = new Castom.JTable_Custom();
        btnTampilkan = new Castom.JButtonCustom();
        btnBatal = new Castom.JButtonCustom();
        TanggalSampai = new com.toedter.calendar.JDateChooser();
        TanggalMulai = new com.toedter.calendar.JDateChooser();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();

        setLayout(new java.awt.CardLayout());

        panelMain.setBackground(new java.awt.Color(255, 255, 255));
        panelMain.setPreferredSize(new java.awt.Dimension(1784, 889));
        panelMain.setLayout(new java.awt.CardLayout());

        panelView.setBackground(new java.awt.Color(255, 255, 255));
        panelView.setPreferredSize(new java.awt.Dimension(1784, 889));

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setText("Data Pengembalian");

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Transaksi > Pengembalian");

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/LaPengembalian.png"))); // NOI18N

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/LaPengembalian.png"))); // NOI18N

        btnPrint.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/printer.png"))); // NOI18N
        btnPrint.setText("PRINT");
        btnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrintActionPerformed(evt);
            }
        });

        txtSearch.setText("Search");
        txtSearch.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N
        txtSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSearchActionPerformed(evt);
            }
        });
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtSearchKeyTyped(evt);
            }
        });

        tableTiket.setModel(new javax.swing.table.DefaultTableModel(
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
        tableTiket.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableTiketMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableTiket);

        btnTampilkan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/monitor.png"))); // NOI18N
        btnTampilkan.setText("TAMPILKAN");
        btnTampilkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTampilkanActionPerformed(evt);
            }
        });

        btnBatal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/close1.png"))); // NOI18N
        btnBatal.setText("BATAL");
        btnBatal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBatalActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("Tanggal Mulai");

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 102, 102));
        jLabel6.setText("Tanggal Sampai");

        javax.swing.GroupLayout panelViewLayout = new javax.swing.GroupLayout(panelView);
        panelView.setLayout(panelViewLayout);
        panelViewLayout.setHorizontalGroup(
            panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelViewLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2)
                        .addGap(53, 53, 53))
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1566, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelViewLayout.createSequentialGroup()
                                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(TanggalMulai, javax.swing.GroupLayout.PREFERRED_SIZE, 284, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel5))
                                .addGap(18, 18, 18)
                                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel6)
                                    .addGroup(panelViewLayout.createSequentialGroup()
                                        .addComponent(TanggalSampai, javax.swing.GroupLayout.PREFERRED_SIZE, 284, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnTampilkan, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(26, 26, 26)
                                        .addComponent(btnPrint, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(26, 26, 26)
                                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        panelViewLayout.setVerticalGroup(
            panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelViewLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel4)
                    .addComponent(jLabel1)
                    .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel3)
                        .addComponent(jLabel2)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6))
                .addGap(5, 5, 5)
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnPrint, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnTampilkan, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnBatal, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(TanggalSampai, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TanggalMulai, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 597, Short.MAX_VALUE)
                .addContainerGap())
        );

        panelMain.add(panelView, "card2");

        add(panelMain, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void btnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrintActionPerformed

    }//GEN-LAST:event_btnPrintActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchActionPerformed

    private void tableTiketMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableTiketMouseClicked

    }//GEN-LAST:event_tableTiketMouseClicked

    private void txtSearchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyTyped
       searchData();
    }//GEN-LAST:event_txtSearchKeyTyped

    private void btnTampilkanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTampilkanActionPerformed
        // TODO add your handling code here:
       if (TanggalMulai.getDate() == null || TanggalSampai.getDate() == null) {
            JOptionPane.showMessageDialog(LaporanPengembalian.this, "Silakan pilih Tanggal Mulai dan Tanggal Sampai!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        loadData();
    }//GEN-LAST:event_btnTampilkanActionPerformed

    private void btnBatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBatalActionPerformed
        // TODO add your handling code here:
     TanggalMulai.setDate(null);
        TanggalSampai.setDate(null);
        txtSearch.setText("");
        loadData();
    }//GEN-LAST:event_btnBatalActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.toedter.calendar.JDateChooser TanggalMulai;
    private com.toedter.calendar.JDateChooser TanggalSampai;
    private Castom.JButtonCustom btnBatal;
    private Castom.JButtonCustom btnPrint;
    private Castom.JButtonCustom btnTampilkan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel panelView;
    private javax.swing.ButtonGroup rbKelamin;
    private Castom.JTable_Custom tableTiket;
    private Castom.JtextCustom txtSearch;
    // End of variables declaration//GEN-END:variables

 private void loadData() {
        DefaultTableModel model = (DefaultTableModel) tableTiket.getModel();
        getData(model);
    }
    
    private void showPanel(){
        panelMain.removeAll();
        panelMain.add(new LaporanPengembalian(userID));
        panelMain.repaint();
        panelMain.revalidate();
    }

    private void setTabelModel() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("No");
        model.addColumn("ID Pengembalian");
        model.addColumn("ID Peminjaman");
        model.addColumn("Tanggal Peminjaman");
        model.addColumn("Tanggal Pengembalian");
        model.addColumn("Status");
        model.addColumn("ID Pegawai");
        model.addColumn("Nama Pegawai");
        tableTiket.setModel(model);
    }

    private void getData(DefaultTableModel model) {
        model.setRowCount(0);

        String sql = "SELECT id_pengembalian, id_peminjaman, tanggal_peminjaman, tanggal_pengembalian, status, id_pegawai, nama_pegawai " +
                     "FROM pengembalian " +
                     "WHERE tanggal_pengembalian BETWEEN ? AND ? " +
                     "ORDER BY id_pengembalian ASC";

        try {
            Date startDate = TanggalMulai.getDate();
            Date endDate = TanggalSampai.getDate();

            if (startDate == null || endDate == null) {
                startDate = new SimpleDateFormat("yyyy-MM-dd").parse("2000-01-01");
                endDate = new SimpleDateFormat("yyyy-MM-dd").parse("2099-12-31");
            }

            try (PreparedStatement st = conn.prepareStatement(sql)) {
                st.setDate(1, new java.sql.Date(startDate.getTime()));
                st.setDate(2, new java.sql.Date(endDate.getTime()));

                try (ResultSet rs = st.executeQuery()) {
                    int no = 1;
                    while (rs.next()) {
                        String idPengembalian = rs.getString("id_pengembalian");
                        String idPeminjaman = rs.getString("id_peminjaman") != null ? rs.getString("id_peminjaman") : "";
                        String tanggalPeminjaman = rs.getString("tanggal_peminjaman") != null ? rs.getString("tanggal_peminjaman") : "";
                        String tanggalPengembalian = rs.getString("tanggal_pengembalian") != null ? rs.getString("tanggal_pengembalian") : "";
                        String status = rs.getString("status") != null ? rs.getString("status") : "Lengkap";
                        String idPegawai = rs.getString("id_pegawai") != null ? rs.getString("id_pegawai") : "";
                        String namaPegawai = rs.getString("nama_pegawai") != null ? rs.getString("nama_pegawai") : "";

                        Object[] rowData = {no++, idPengembalian, idPeminjaman, tanggalPeminjaman, tanggalPengembalian, status, idPegawai, namaPegawai};
                        model.addRow(rowData);
                    }
                }
            }
        } catch (Exception e) {
            Logger.getLogger(LaporanPengembalian.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
  
    private void searchData() {
        String kataKunci = txtSearch.getText().trim();
        DefaultTableModel model = (DefaultTableModel) tableTiket.getModel();
        model.setRowCount(0);

        String sql = "SELECT id_pengembalian, id_peminjaman, tanggal_peminjaman, tanggal_pengembalian, status, id_pegawai, nama_pegawai " +
                     "FROM pengembalian " +
                     "WHERE (id_pengembalian LIKE ? OR id_peminjaman LIKE ? OR tanggal_peminjaman LIKE ? OR tanggal_pengembalian LIKE ? OR status LIKE ? OR id_pegawai LIKE ? OR nama_pegawai LIKE ?) " +
                     "ORDER BY id_pengembalian ASC";

        try (PreparedStatement st = conn.prepareStatement(sql)) {
            String searchPattern = "%" + kataKunci + "%";
            st.setString(1, searchPattern);
            st.setString(2, searchPattern);
            st.setString(3, searchPattern);
            st.setString(4, searchPattern);
            st.setString(5, searchPattern);
            st.setString(6, searchPattern);
            st.setString(7, searchPattern);

            try (ResultSet rs = st.executeQuery()) {
                int no = 1;
                while (rs.next()) {
                    String idPengembalian = rs.getString("id_pengembalian");
                    String idPeminjaman = rs.getString("id_peminjaman") != null ? rs.getString("id_peminjaman") : "";
                    String tanggalPeminjaman = rs.getString("tanggal_peminjaman") != null ? rs.getString("tanggal_peminjaman") : "";
                    String tanggalPengembalian = rs.getString("tanggal_pengembalian") != null ? rs.getString("tanggal_pengembalian") : "";
                    String status = rs.getString("status") != null ? rs.getString("status") : "Lengkap";
                    String idPegawai = rs.getString("id_pegawai") != null ? rs.getString("id_pegawai") : "";
                    String namaPegawai = rs.getString("nama_pegawai") != null ? rs.getString("nama_pegawai") : "";

                    Object[] rowData = {no++, idPengembalian, idPeminjaman, tanggalPeminjaman, tanggalPengembalian, status, idPegawai, namaPegawai};
                    model.addRow(rowData);
                }
            }
        } catch (SQLException e) {
            Logger.getLogger(LaporanPengembalian.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat mencari data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actionButton() {
        btnTampilkan.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (TanggalMulai.getDate() == null || TanggalSampai.getDate() == null) {
                    JOptionPane.showMessageDialog(LaporanPengembalian.this, "Silakan pilih Tanggal Mulai dan Tanggal Sampai!", "Validasi", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                loadData();
            }
        });

        btnBatal.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TanggalMulai.setDate(null);
                TanggalSampai.setDate(null);
                txtSearch.setText("");
                loadData();
            }
        });

        btnPrint.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    cetakLaporan();
                } catch (SQLException ex) {
                    Logger.getLogger(LaporanPengembalian.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
        
        txtSearch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                searchData();
            }
        });
    }
    
    private void cetakLaporan() throws SQLException {
        Date tanggalMulai = TanggalMulai.getDate();
        Date tanggalAkhir = TanggalSampai.getDate();

        if (tanggalMulai == null || tanggalAkhir == null) {
            JOptionPane.showMessageDialog(this, "Silakan pilih Tanggal Mulai dan Tanggal Sampai!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (conn == null || conn.isClosed()) {
            JOptionPane.showMessageDialog(this, "Koneksi ke database gagal!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String reportPath = "src/Report/LaporanPengembalian.jasper";
            HashMap<String, Object> parameters = new HashMap<>();
            parameters.put("tanggalMulai", new java.sql.Date(tanggalMulai.getTime()));
            parameters.put("tanggalAkhir", new java.sql.Date(tanggalAkhir.getTime()));

            JasperPrint print = JasperFillManager.fillReport(reportPath, parameters, conn);
            JasperViewer viewer = new JasperViewer(print, false);
            viewer.setExtendedState(JasperViewer.MAXIMIZED_BOTH);
            viewer.setVisible(true);
        } catch (JRException e) {
            Logger.getLogger(LaporanPengembalian.class.getName()).log(Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(this, "Gagal mencetak laporan: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
 }