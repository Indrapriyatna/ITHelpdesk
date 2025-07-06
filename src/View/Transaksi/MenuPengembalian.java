package View.Transaksi;

import View.Master.MenuKategorii;
import View.Master.MenuPegawaii;
import com.mysql.cj.protocol.Resultset;
import config.Database;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.animation.Animation.Status;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;


public final class MenuPengembalian extends javax.swing.JPanel {
  
    private final Connection conn;
    private String userID;
    private String id_peminjaman;
    
    public MenuPengembalian(String userID) {
       initComponents();
       
       conn = Database.getConnection();
       this.userID = userID;
       setTabelModel();
       setTabelModelSementara();
       loadData();
       loadDataSementara();
       actionButton();
       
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
        txtSearch = new Castom.JtextCustom();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablePengembalian = new Castom.JTable_Custom();
        panelAdd = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        btnSave = new Castom.JButtonCustom();
        panelCustom1 = new Castom.PanelCustom();
        txt_ID = new Castom.JtextCustom();
        tglPengembalian = new com.toedter.calendar.JDateChooser();
        jLabel23 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        txtIdPeminjaman = new Castom.JtextCustom();
        txtTglPeminjaman = new Castom.JtextCustom();
        txtIdPegawai = new Castom.JtextCustom();
        txtNama = new Castom.JtextCustom();
        btnSetPeminjaman = new javax.swing.JButton();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        txtIdPerangkat = new Castom.JtextCustom();
        txtJenis = new Castom.JtextCustom();
        txtMerek = new Castom.JtextCustom();
        txtModel = new Castom.JtextCustom();
        btnSetPerangkat = new javax.swing.JButton();
        jLabel28 = new javax.swing.JLabel();
        cboStatus = new javax.swing.JComboBox<>();
        btnUbah = new Castom.JButtonCustom();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabelData = new Castom.JTable_Custom();
        btnDelete = new Castom.JButtonCustom();
        btnCancel = new Castom.JButtonCustom();
        btnCancel2 = new Castom.JButtonCustom();
        jLabel32 = new javax.swing.JLabel();
        txtSN = new Castom.JtextCustom();
        txtKondisi = new Castom.JtextCustom();
        txtKeterangan = new Castom.JtextCustom();
        jLabel31 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();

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

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/pengembalian.png"))); // NOI18N

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/pengembalian.png"))); // NOI18N

        btnTambah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/add .png"))); // NOI18N
        btnTambah.setText("TAMBAH");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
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

        tablePengembalian.setModel(new javax.swing.table.DefaultTableModel(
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
        tablePengembalian.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablePengembalianMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablePengembalian);

        javax.swing.GroupLayout panelViewLayout = new javax.swing.GroupLayout(panelView);
        panelView.setLayout(panelViewLayout);
        panelViewLayout.setHorizontalGroup(
            panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelViewLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnTambah, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelViewLayout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel1)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelViewLayout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel2)
                                .addGap(5, 5, 5))))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1566, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(203, Short.MAX_VALUE))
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
                .addGap(38, 38, 38)
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 703, Short.MAX_VALUE)
                .addContainerGap())
        );

        panelMain.add(panelView, "card2");

        panelAdd.setBackground(new java.awt.Color(255, 255, 255));
        panelAdd.setPreferredSize(new java.awt.Dimension(1784, 889));

        jLabel5.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 102, 102));
        jLabel5.setText("Tambah Data Pengembalaian");

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 102, 102));
        jLabel6.setText("Transaksi > Pengembalian");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/pengembalian.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/pengembalian.png"))); // NOI18N

        btnSave.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/save1.png"))); // NOI18N
        btnSave.setText("SIMPAN");
        btnSave.setFillOriginal(new java.awt.Color(0, 153, 255));
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });

        panelCustom1.setRoundBottomLeft(20);
        panelCustom1.setRoundBottomRight(20);
        panelCustom1.setRoundTopLeft(20);
        panelCustom1.setRoundTopRight(20);

        txt_ID.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N
        txt_ID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_IDActionPerformed(evt);
            }
        });

        jLabel23.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(102, 102, 102));
        jLabel23.setText("ID Pengembalian");

        jLabel30.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(102, 102, 102));
        jLabel30.setText("Tanggal Pengembalian");

        javax.swing.GroupLayout panelCustom1Layout = new javax.swing.GroupLayout(panelCustom1);
        panelCustom1.setLayout(panelCustom1Layout);
        panelCustom1Layout.setHorizontalGroup(
            panelCustom1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCustom1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel23)
                .addGap(18, 18, 18)
                .addComponent(txt_ID, javax.swing.GroupLayout.PREFERRED_SIZE, 331, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel30)
                .addGap(18, 18, 18)
                .addComponent(tglPengembalian, javax.swing.GroupLayout.PREFERRED_SIZE, 312, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24))
        );
        panelCustom1Layout.setVerticalGroup(
            panelCustom1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCustom1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelCustom1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(tglPengembalian, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelCustom1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel23)
                        .addComponent(txt_ID, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel30)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel19.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(102, 102, 102));
        jLabel19.setText("ID Peminjaman");

        jLabel20.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(102, 102, 102));
        jLabel20.setText("Tanggal Peminjaman");

        jLabel21.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(102, 102, 102));
        jLabel21.setText("ID Pegawai");

        jLabel22.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(102, 102, 102));
        jLabel22.setText("Nama ");

        txtIdPeminjaman.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N

        txtTglPeminjaman.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N

        txtIdPegawai.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N

        txtNama.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N

        btnSetPeminjaman.setText("...");
        btnSetPeminjaman.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnSetPeminjamanMouseClicked(evt);
            }
        });
        btnSetPeminjaman.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSetPeminjamanActionPerformed(evt);
            }
        });

        jLabel24.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(102, 102, 102));
        jLabel24.setText("ID Perangkat");

        jLabel25.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(102, 102, 102));
        jLabel25.setText("Jenis Perangkat");

        jLabel26.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(102, 102, 102));
        jLabel26.setText("Merek");

        jLabel27.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(102, 102, 102));
        jLabel27.setText("Model");

        txtIdPerangkat.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N

        txtJenis.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N

        txtMerek.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N

        txtModel.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N
        txtModel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtModelActionPerformed(evt);
            }
        });

        btnSetPerangkat.setText("...");
        btnSetPerangkat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSetPerangkatActionPerformed(evt);
            }
        });

        jLabel28.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(102, 102, 102));
        jLabel28.setText("Status");

        cboStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Lengkap ", "Rusak ", "Hilang", " " }));
        cboStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboStatusActionPerformed(evt);
            }
        });

        btnUbah.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/add .png"))); // NOI18N
        btnUbah.setText("UBAH");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });

        tabelData.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tabelData);

        btnDelete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/close1.png"))); // NOI18N
        btnDelete.setText("HAPUS");
        btnDelete.setFillClick(new java.awt.Color(153, 0, 51));
        btnDelete.setFillOriginal(new java.awt.Color(255, 0, 51));
        btnDelete.setFillOver(new java.awt.Color(204, 0, 51));
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });

        btnCancel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/close1.png"))); // NOI18N
        btnCancel.setText("BATAL");
        btnCancel.setFillClick(new java.awt.Color(153, 0, 51));
        btnCancel.setFillOriginal(new java.awt.Color(255, 102, 0));
        btnCancel.setFillOver(new java.awt.Color(204, 102, 0));
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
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

        jLabel32.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel32.setForeground(new java.awt.Color(102, 102, 102));
        jLabel32.setText("Serial Number");

        txtSN.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N
        txtSN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSNActionPerformed(evt);
            }
        });

        txtKondisi.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N

        txtKeterangan.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N

        jLabel31.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(102, 102, 102));
        jLabel31.setText("Kondisi Perangkat");

        jLabel33.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel33.setForeground(new java.awt.Color(102, 102, 102));
        jLabel33.setText("Keterangan");

        javax.swing.GroupLayout panelAddLayout = new javax.swing.GroupLayout(panelAdd);
        panelAdd.setLayout(panelAddLayout);
        panelAddLayout.setHorizontalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel7)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel6)
                                .addGap(2, 2, 2))))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGap(5, 5, 5)
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panelAddLayout.createSequentialGroup()
                                        .addGap(9, 9, 9)
                                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(panelAddLayout.createSequentialGroup()
                                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel20)
                                                    .addComponent(jLabel19)
                                                    .addComponent(jLabel21)
                                                    .addComponent(jLabel22))
                                                .addGap(30, 30, 30)
                                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                    .addComponent(txtIdPeminjaman, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 282, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(txtIdPegawai, javax.swing.GroupLayout.PREFERRED_SIZE, 282, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(txtTglPeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                    .addComponent(txtNama, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 282, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(btnSetPeminjaman))
                                            .addGroup(panelAddLayout.createSequentialGroup()
                                                .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(30, 30, 30)
                                                .addComponent(btnCancel2, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGap(50, 50, 50)
                                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(panelAddLayout.createSequentialGroup()
                                                .addGap(3, 3, 3)
                                                .addComponent(jLabel24))
                                            .addComponent(jLabel25)
                                            .addComponent(jLabel32)
                                            .addComponent(jLabel27)
                                            .addComponent(jLabel26))
                                        .addGap(18, 18, 18)
                                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(txtSN, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(txtModel, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createSequentialGroup()
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 1, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                                    .addComponent(txtIdPerangkat, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(txtJenis, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(txtMerek, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                        .addGap(18, 18, 18)
                                        .addComponent(btnSetPerangkat)
                                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(panelAddLayout.createSequentialGroup()
                                                .addGap(46, 46, 46)
                                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createSequentialGroup()
                                                        .addComponent(jLabel33)
                                                        .addGap(76, 76, 76))
                                                    .addGroup(panelAddLayout.createSequentialGroup()
                                                        .addComponent(jLabel28)
                                                        .addGap(122, 122, 122))))
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createSequentialGroup()
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel31)
                                                .addGap(18, 18, 18)))
                                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtKondisi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(txtKeterangan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(cboStatus, 0, 422, Short.MAX_VALUE)))
                                    .addComponent(panelCustom1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addComponent(jScrollPane2))))
                .addContainerGap())
        );
        panelAddLayout.setVerticalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jLabel8))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel7)
                                .addComponent(jLabel6)))))
                .addGap(20, 20, 20)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addComponent(panelCustom1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(jLabel24))
                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(panelAddLayout.createSequentialGroup()
                            .addGap(26, 26, 26)
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtIdPeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnSetPeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel19))
                            .addGap(15, 15, 15)
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtTglPeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel20))
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(panelAddLayout.createSequentialGroup()
                                    .addGap(25, 25, 25)
                                    .addComponent(jLabel21))
                                .addGroup(panelAddLayout.createSequentialGroup()
                                    .addGap(15, 15, 15)
                                    .addComponent(txtIdPegawai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(panelAddLayout.createSequentialGroup()
                                    .addGap(22, 22, 22)
                                    .addComponent(jLabel22))
                                .addGroup(panelAddLayout.createSequentialGroup()
                                    .addGap(15, 15, 15)
                                    .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGap(15, 15, 15)
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnCancel2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel32)))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createSequentialGroup()
                            .addGap(28, 28, 28)
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtIdPerangkat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnSetPerangkat, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtKondisi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel31))
                            .addGap(14, 14, 14)
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtJenis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel25)
                                .addComponent(txtKeterangan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel33))
                            .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(panelAddLayout.createSequentialGroup()
                                    .addGap(15, 15, 15)
                                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(txtMerek, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel26))
                                    .addGap(15, 15, 15)
                                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(txtModel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel27)))
                                .addGroup(panelAddLayout.createSequentialGroup()
                                    .addGap(34, 34, 34)
                                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(cboStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel28))))
                            .addGap(15, 15, 15)
                            .addComponent(txtSN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(25, 25, 25)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 332, Short.MAX_VALUE))
        );

        panelMain.add(panelAdd, "card2");

        add(panelMain, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        panelMain.removeAll();
        panelMain.add(panelAdd);
        panelMain.revalidate();
        panelMain.repaint();  
        
        txt_ID.setText(setIDPengembalian());
       if(btnTambah.getText().equals("UBAH")){
           dataTabelSementara();
           btnSave.setText("PERBARUI");
           
       }
    }//GEN-LAST:event_btnTambahActionPerformed

    private void txtSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSearchActionPerformed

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

    private void tablePengembalianMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablePengembalianMouseClicked
        if(btnTambah.getText().equals("TAMBAH")){
            btnTambah.setText("UBAH");
            btnDelete.setVisible(true);
            
           
        }
        
    }//GEN-LAST:event_tablePengembalianMouseClicked

    private void txtSearchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyTyped
       searchData();
    }//GEN-LAST:event_txtSearchKeyTyped

    private void txt_IDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_IDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_IDActionPerformed

    private void btnSetPeminjamanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSetPeminjamanMouseClicked

    }//GEN-LAST:event_btnSetPeminjamanMouseClicked

    private void btnSetPeminjamanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSetPeminjamanActionPerformed
     
        txtIdPeminjaman.setEnabled(false);
        txtTglPeminjaman.setEnabled(false);
        txtIdPegawai.setEnabled(false);
        txtNama.setEnabled(false);
    }//GEN-LAST:event_btnSetPeminjamanActionPerformed

    private void btnSetPerangkatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSetPerangkatActionPerformed
       
        txtIdPerangkat.setEnabled(false);
        txtJenis.setEnabled(false);
        txtMerek.setEnabled(false);
        txtModel.setEnabled(false);
        txtSN.setEnabled(false);

    }//GEN-LAST:event_btnSetPerangkatActionPerformed

    private void cboStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboStatusActionPerformed
     
    }//GEN-LAST:event_cboStatusActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
       
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void txtModelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtModelActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtModelActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCancelActionPerformed

    private void btnCancel2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancel2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCancel2ActionPerformed

    private void txtSNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSNActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtSNActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Castom.JButtonCustom btnCancel;
    private Castom.JButtonCustom btnCancel2;
    private Castom.JButtonCustom btnDelete;
    private Castom.JButtonCustom btnSave;
    public static javax.swing.JButton btnSetPeminjaman;
    private javax.swing.JButton btnSetPerangkat;
    private Castom.JButtonCustom btnTambah;
    private Castom.JButtonCustom btnUbah;
    private javax.swing.JComboBox<String> cboStatus;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPanel panelAdd;
    private Castom.PanelCustom panelCustom1;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel panelView;
    private javax.swing.ButtonGroup rbKelamin;
    private Castom.JTable_Custom tabelData;
    private Castom.JTable_Custom tablePengembalian;
    private com.toedter.calendar.JDateChooser tglPengembalian;
    public static Castom.JtextCustom txtIdPegawai;
    public static Castom.JtextCustom txtIdPeminjaman;
    public static Castom.JtextCustom txtIdPerangkat;
    public static Castom.JtextCustom txtJenis;
    public static Castom.JtextCustom txtKeterangan;
    public static Castom.JtextCustom txtKondisi;
    public static Castom.JtextCustom txtMerek;
    public static Castom.JtextCustom txtModel;
    public static Castom.JtextCustom txtNama;
    public static Castom.JtextCustom txtSN;
    private Castom.JtextCustom txtSearch;
    public static Castom.JtextCustom txtTglPeminjaman;
    private Castom.JtextCustom txt_ID;
    // End of variables declaration//GEN-END:variables

    private void loadData() {
        getData((DefaultTableModel) tablePengembalian.getModel());
        btnDelete.setVisible(false);
        
    }
    
    private void loadDataSementara(){
    getDataSementara((DefaultTableModel) tabelData.getModel());
    btnDelete.setVisible(false);
    btnCancel2.setVisible(false);
   
}

    
    private void showPanel(){
        panelMain.removeAll();
        panelMain.add(new MenuPengembalian(userID));
        panelMain.repaint();
        panelMain.revalidate();
        
    }
   private void resetForm() {
   txt_ID.setText("");
   txtJenis.setText("");
   txtMerek.setText("");
   }
   
   private void resetFormPerangkat(){
       txtIdPerangkat.setText("");
       txtJenis.setText("");
       txtMerek.setText("");
       txtModel.setText("");
       txtSN.setText("");
   }

private void setTabelModel() {
    DefaultTableModel model = new DefaultTableModel();
    model.addColumn("ID Pengembalian");
    model.addColumn("ID Peminjaman");
    model.addColumn("Tanggal Peminjaman");
    model.addColumn("Tanggal Pengembalian"); // diperbaiki
    model.addColumn("Status");
    model.addColumn("ID Pegawai");
    model.addColumn("Nama Pegawai");
   
    tablePengembalian.setModel(model);
}



  private void getData(DefaultTableModel model) {
    model.setRowCount(0); 

    String sql = "SELECT tk.id_pengembalian, tk.id_peminjaman, tk.tanggal_peminjaman, " +
                 "tk.tanggal_pengembalian, tk.status, pg.id_pegawai, pg.nama AS nama_pegawai " +
                 "FROM pengembalian tk " +
                 "INNER JOIN pegawaii pg ON tk.id_pegawai = pg.id_pegawai " +
                 "ORDER BY tk.id_pengembalian ASC";

    try (PreparedStatement st = conn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {

        while (rs.next()) {
            String idPengembalian = rs.getString("id_pengembalian");
            String idPeminjaman = rs.getString("id_peminjaman");
            String tglPeminjaman = rs.getString("tanggal_peminjaman");
            String tglPengembalian = rs.getString("tanggal_pengembalian");
            String status = rs.getString("status");
            String idPegawai = rs.getString("id_pegawai");
            String namaPegawai = rs.getString("nama_pegawai");

            Object[] rowData = {
                idPengembalian,
                idPeminjaman,
                tglPeminjaman,
                tglPengembalian,
                status,
                idPegawai,
                namaPegawai
            };
            model.addRow(rowData);
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuPengembalian.class.getName()).log(Level.SEVERE, null, e);
        JOptionPane.showMessageDialog(null, "Gagal mengambil data:\n" + e.getMessage());
    }
}



  

  private void actionButton() {
    btnTambah.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            panelMain.removeAll();
            panelMain.add(panelAdd);
            panelMain.repaint();
            panelMain.revalidate();

            txt_ID.setText(setIDPengembalian());
            btnUbah.setText("TAMBAH");
            
        }
    });
  
  btnSave.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        if (btnSave.getText().equals("TAMBAH")) {
            btnSave.setText("SIMPAN");
        } 
        else if (btnSave.getText().equals("SIMPAN")) {
            insertData();
            
            deleteDataSementara();
            resetForm();
            loadData();
            showPanel();
        } 
        else if (btnSave.getText().equals("PERBARUI")) {
            updateData();
            resetForm();
            loadData();
            showPanel();
        }
    }
});
   btnUbah.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        if(btnUbah.getText().equals("TAMBAH")) {
              insertDataSementara();
          }else if(btnUbah.getText().equals("UBAH")){
                updateData();
                
    }
    }
});

  btnDelete.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        deleteData();
    }
});

  
  
  btnCancel2.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        loadDataSementara();
        resetFormPerangkat();
        btnUbah.setText("Tambah");
    }
});
  
  btnCancel.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        showPanel();
        loadData();
    }
});

txtSearch.addKeyListener(new KeyAdapter() {
    @Override
    public void keyReleased(KeyEvent e) {
        searchData();
    }
});

tablePengembalian.addMouseListener(new MouseAdapter() {
    @Override
    public void mouseClicked(MouseEvent e) {
      
    }
        });
tabelData.addMouseListener(new MouseAdapter() {
    @Override
    public void mouseClicked(MouseEvent e) {
        btnUbah.setText("UBAH");
        btnDelete.setVisible(true);
        btnCancel2.setVisible(true);
        dataTabelSementara();
        
    }
        });

btnSetPeminjaman.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        setPeminjaman();
   }
});

btnSetPerangkat.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        setPerangkat();
   }
});

cboStatus.addActionListener(new ActionListener () {
        @Override
        public void actionPerformed(ActionEvent ae) {
          if(btnUbah.getText().equals("TAMBAH")) {
              insertDataSementara();
          }else if(btnUbah.getText().equals("UBAH")){
            updateData();
        }
          
          
        }
    
});
}

  private String setIDPengembalian() {
    String urutan = null;
    Date now = new Date();
    SimpleDateFormat noFormat = new SimpleDateFormat("yyMM");
    String no = noFormat.format(now);  

    String sql = "SELECT RIGHT(id_pengembalian, 3) AS Nomor " +
             "FROM pengembalian " +
             "WHERE id_pengembalian LIKE ? " +
             "ORDER BY id_pengembalian DESC " +
             "LIMIT 1";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setString(1, "PGN" + no + "%");

        try (ResultSet rs = st.executeQuery()) {
            if (rs.next()) {
                int nomor = Integer.parseInt(rs.getString("Nomor")) + 1;
                urutan = "PGN" + no + String.format("%03d", nomor);
            } else {
                urutan = "PGN" + no + "001"; // 
            }
        }
    } catch (SQLException e) {
        java.util.logging.Logger.getLogger(MenuPengembalian.class.getName()).log(Level.SEVERE, null, e);
    }

    return urutan;
}
 private void setTabelModelSementara() {
    DefaultTableModel model = new DefaultTableModel();
    
    model.addColumn("ID Perangkat");
    model.addColumn("Jenis Perangkat");
    model.addColumn("Merek");
    model.addColumn("Model");
    model.addColumn("Serial Number");
    model.addColumn("Kondisi Perangkat");
    model.addColumn("Keterangan");
    model.addColumn("Status");
    
    tabelData.setModel(model);
}




  private void getDataSementara(DefaultTableModel model) {
    model.setRowCount(0); // Bersihkan tabel

    String sql = "SELECT id_perangkat, jenis_perangkat, merek, model, serial_number, " +
                 "kondisi_perangkat, keterangan, status FROM pengembalian_sementara";

    try (PreparedStatement st = conn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {

        while (rs.next()) {
            Object[] rowData = {
                rs.getString("id_perangkat"),
                rs.getString("jenis_perangkat"),
                rs.getString("merek"),
                rs.getString("model"),
                rs.getString("serial_number"),
                rs.getString("kondisi_perangkat"),
                rs.getString("keterangan"),
                rs.getString("status")
            };
            model.addRow(rowData);
        }

    } catch (SQLException e) {
        Logger.getLogger(MenuPengembalian.class.getName()).log(Level.SEVERE, null, e);
        JOptionPane.showMessageDialog(null, "Gagal mengambil data sementara:\n" + e.getMessage());
    }
}




   
 private void setPeminjaman() {
    boolean closable = true;

  
    DataPeminjaman peminjaman = new DataPeminjaman(null, closable);
    peminjaman.setVisible(true);

   
    txtIdPeminjaman.setText(peminjaman.getIdPeminjaman());
    txtTglPeminjaman.setText(peminjaman.getTglPeminjaman());
    txtIdPegawai.setText(peminjaman.getidPegawai());
    txtNama.setText(peminjaman.getnamaPegawai());

  
    txtIdPeminjaman.setEnabled(false);
    txtTglPeminjaman.setEnabled(false);
    txtIdPegawai.setEnabled(false);
    txtNama.setEnabled(false);
}

 
 private void setPerangkat() {
    boolean closable = true;
    DataPerangkat perangkat = new DataPerangkat(null, closable); // Dialog pilihan perangkat
    perangkat.setVisible(true);

    txtIdPerangkat.setText(perangkat.getidPerangkat());
    txtJenis.setText(perangkat.getjenisPerangkat());
    txtMerek.setText(perangkat.getmerek());
    txtModel.setText(perangkat.getmodel());
    txtSN.setText(perangkat.getserialNumber());

    txtIdPerangkat.setEnabled(false);
    txtJenis.setEnabled(false);
    txtMerek.setEnabled(false);
    txtModel.setEnabled(false);
}

 
private void insertDataSementara() {
    String idPerangkat = txtIdPerangkat.getText().trim();
    String jenis = txtJenis.getText().trim();
    String merek = txtMerek.getText().trim();
    String model = txtModel.getText().trim();
    String SN = txtSN.getText().trim();
    String kondisi = txtKondisi.getText().trim(); 
    String keterangan = txtKeterangan.getText().trim(); 
    String status = cboStatus.getSelectedItem() != null ? cboStatus.getSelectedItem().toString() : "";

    
   
    

    try {
        String sql = "INSERT INTO pengembalian_sementara " +
                     "(id_perangkat, jenis_perangkat, merek, model, serial_number, kondisi_perangkat, keterangan, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, idPerangkat);
            st.setString(2, jenis);
            st.setString(3, merek);
            st.setString(4, model);
            st.setString(5, SN);
            st.setString(6, kondisi);
            st.setString(7, keterangan);
            st.setString(8, status);

            st.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data sementara berhasil disimpan.", "Sukses", JOptionPane.INFORMATION_MESSAGE);

            loadDataSementara();
            resetFormPerangkat();

            if (status.equalsIgnoreCase("Dikembalikan")) {
                if (btnSave != null) btnSave.requestFocus();
            } else {
                if (btnSetPerangkat != null) btnSetPerangkat.requestFocus();
            }
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuPengembalian.class.getName()).log(Level.SEVERE, null, e);
        JOptionPane.showMessageDialog(this, "Gagal menyimpan data:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}





private String getStatus(String statusFilter) {
    String status = "";

    try {
        String sql = "SELECT status FROM pengembalian_sementara WHERE status = ?";
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, statusFilter);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                status = rs.getString("status");
            }
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuPengembalian.class.getName()).log(Level.SEVERE, null, e);
    }

    return status;
}



private void insertData() {
    String idPengembalian = txt_ID.getText().trim();
    String idPeminjaman = txtIdPeminjaman.getText().trim();
    String tglPeminjaman = txtTglPeminjaman.getText().trim(); // TEXT FIELD

    String tglpengembalian = "";
    if (tglPengembalian.getDate() != null) {
        tglpengembalian = new SimpleDateFormat("yyyy-MM-dd").format(tglPengembalian.getDate());
    }

    String idPegawai = txtIdPegawai.getText().trim();
    String namaPegawai = txtNama.getText().trim();

    // Validasi dasar
   if (idPegawai.isEmpty() || namaPegawai.isEmpty() || idPeminjaman.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Validasi", JOptionPane.ERROR_MESSAGE);
    return;
}


    String status = "";

    try {
        // Ambil status dari pengembalian_sementara
        String ambilStatus = "SELECT DISTINCT status FROM pengembalian_sementara";
        try (PreparedStatement st = conn.prepareStatement(ambilStatus);
             ResultSet rs = st.executeQuery()) {

            StringBuilder sb = new StringBuilder();
            while (rs.next()) {
                if (sb.length() > 0) sb.append(", ");
                sb.append(rs.getString("status"));
            }
            status = sb.toString();
        }

        if (status.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Data perangkat belum dikembalikan atau belum dipilih statusnya.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Cek ID Pengembalian duplikat
        String cekSql = "SELECT COUNT(*) FROM pengembalian WHERE id_pengembalian = ?";
        try (PreparedStatement cekSt = conn.prepareStatement(cekSql)) {
            cekSt.setString(1, idPengembalian);
            ResultSet rs = cekSt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                JOptionPane.showMessageDialog(this, "ID pengembalian sudah digunakan.", "Duplikat", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        // Insert ke tabel pengembalian
        String sql = "INSERT INTO pengembalian " +
                     "(id_pengembalian, id_peminjaman, tanggal_peminjaman, tanggal_pengembalian, status, id_pegawai, nama_pegawai) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, idPengembalian);
            st.setString(2, idPeminjaman);
            st.setString(3, tglPeminjaman);
            st.setString(4, tglpengembalian);
            st.setString(5, status);
            st.setString(6, idPegawai);
            st.setString(7, namaPegawai);

            int rowInserted = st.executeUpdate();
            if (rowInserted > 0) {
                JOptionPane.showMessageDialog(this, "Data pengembalian berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                resetForm();
                getData((DefaultTableModel) tablePengembalian.getModel(), 0, 10);
                showPanel();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menambahkan data pengembalian.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            }
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuPengembalian.class.getName()).log(Level.SEVERE, "Error inserting data: ", e);
        JOptionPane.showMessageDialog(this, "Error database: " + e.getMessage(), "Gagal", JOptionPane.ERROR_MESSAGE);
    }
}




private void loadTabelData() {
    DefaultTableModel model = (DefaultTableModel) tabelData.getModel();
    model.setRowCount(0);

    String sql = "SELECT id_pengembalian, id_peminjaman, tanggal_peminjaman, tanggal_pengembalian, status, id_pegawai, nama_pegawai " +
                 "FROM pengembalian_it ORDER BY id_pengembalian ASC";

    try (PreparedStatement st = conn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {

        while (rs.next()) {
            Object[] row = {
                rs.getString("id_pengembalian"),
                rs.getString("id_peminjaman"),
                rs.getString("tanggal_peminjaman"),
                rs.getString("tanggal_pengembalian"),
                rs.getString("status"),
                rs.getString("id_pegawai"),
                rs.getString("nama_pegawai")
            };
            model.addRow(row);
        }

    } catch (SQLException e) {
        Logger.getLogger(MenuPengembalian.class.getName()).log(Level.SEVERE, null, e);
        JOptionPane.showMessageDialog(this,
            "Gagal memuat data tabel:\n" + e.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE);
    }
}





private void dataTabelSementara() {
    int row = tabelData.getSelectedRow(); 

    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Silakan pilih data terlebih dahulu dari tabel.");
        return;
    }

    jLabel5.setText("Perbarui Data Pengembalian");
    btnSetPerangkat.setEnabled(false);

    // Nonaktifkan input
    txtIdPerangkat.setEnabled(false);
    txtJenis.setEnabled(false);
    txtMerek.setEnabled(false);
    txtModel.setEnabled(false);

    // Set data ke form
    txtIdPerangkat.setText(tabelData.getValueAt(row, 0).toString());
    txtJenis.setText(tabelData.getValueAt(row, 1).toString());
    txtMerek.setText(tabelData.getValueAt(row, 2).toString());
    txtModel.setText(tabelData.getValueAt(row, 3).toString());
    txtSN.setText(tabelData.getValueAt(row, 4).toString());
    txtKondisi.setText(tabelData.getValueAt(row, 5).toString());
    txtKeterangan.setText(tabelData.getValueAt(row, 6).toString());
    cboStatus.setSelectedItem(tabelData.getValueAt(row, 7).toString());
}



   
   private void getData(DefaultTableModel model, int offset, int limit) {
    model.setRowCount(0);

    String sql = "SELECT tk.id_pengembalian, tk.id_peminjaman, tk.tanggal_peminjaman, " +
                 "tk.tanggal_pengembalian, tk.status, pg.id_pegawai, pg.nama AS nama_pegawai " +
                 "FROM pengembalian tk " +
                 "INNER JOIN pegawaii pg ON tk.id_pegawai = pg.id_pegawai " +
                 "ORDER BY tk.id_pengembalian ASC LIMIT ?, ?";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setInt(1, offset);
        st.setInt(2, limit);

        try (ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                String idPengembalian = rs.getString("id_pengembalian");
                String idPeminjaman = rs.getString("id_peminjaman");
                String tglPeminjaman = rs.getString("tanggal_peminjaman");
                String tglPengembalian = rs.getString("tanggal_pengembalian");
                String status = rs.getString("status");
                String idPegawai = rs.getString("id_pegawai");
                String namaPegawai = rs.getString("nama_pegawai");

                Object[] rowData = {
                    idPengembalian, idPeminjaman, tglPeminjaman, tglPengembalian, status, idPegawai, namaPegawai
                };

                model.addRow(rowData);
            }
        }

    } catch (SQLException e) {
        Logger.getLogger(MenuPengembalian.class.getName()).log(Level.SEVERE, null, e);
        JOptionPane.showMessageDialog(null, "Gagal mengambil data:\n" + e.getMessage());
    }
}






   private void updateData() {
    String idPerangkat = txtIdPerangkat.getText();
    String status = cboStatus.getSelectedItem() != null ? cboStatus.getSelectedItem().toString() : "";

    if (status.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Validasi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        String sql = "UPDATE pengembalian_sementara SET status = ? WHERE id_perangkat = ?";
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, status);
            st.setString(2, idPerangkat);

            int rowUpdate = st.executeUpdate();
            if (rowUpdate > 0) {
                JOptionPane.showMessageDialog(this, "Data berhasil diperbarui!");
                resetFormPerangkat();
                loadDataSementara();
                
            } else {
                JOptionPane.showMessageDialog(this, "Tidak ada data yang diperbarui.");
            }
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuPegawaii.class.getName()).log(Level.SEVERE, null, e);
    }
}



    private void deleteData() {
    int selectedRow = tabelData.getSelectedRow();
    int confirm = JOptionPane.showConfirmDialog(this,
        "Apakah yakin ingin menghapus data ini ?",
        "Konfirmasi Hapus Data",
        JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        String id = tabelData.getValueAt(selectedRow, 0).toString();

        try {
            String sql = "DELETE FROM pengembalian_sementara WHERE id_perangkat=?";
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
            Logger.getLogger(MenuPengembalian.class.getName()).log(Level.SEVERE, null, e);
        }

        resetFormPerangkat();
        loadDataSementara();
        
    }
}

    
private void deleteDataSementara(){
    try {
         String sql = "DELETE FROM pengembalian_sementara";
            try (PreparedStatement st = conn.prepareStatement(sql)) {
                

                st.executeUpdate();
    }
      
    } catch (Exception e) {
         Logger.getLogger(MenuPengembalian.class.getName()).log(Level.SEVERE, null, e);
    }
}

  private void searchData() {
    String kataKunci = txtSearch.getText().trim();
    DefaultTableModel model = (DefaultTableModel) tablePengembalian.getModel();
    model.setRowCount(0); // Bersihkan tabel

    String sql = "SELECT t.id_pengembalian, t.tanggal_peminjaman, t.tanggal_pengembalian, t.status, " +
                 "p.id_pegawai, p.nama AS nama_pegawai " +
                 "FROM pengembalian t " +
                 "INNER JOIN pegawai p ON t.id_pegawai = p.id_pegawai " +
                 "WHERE t.id_pengembalian LIKE ? OR t.tanggal_peminjaman LIKE ? OR p.nama LIKE ?";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setString(1, "%" + kataKunci + "%");
        st.setString(2, "%" + kataKunci + "%");
        st.setString(3, "%" + kataKunci + "%");

        ResultSet rs = st.executeQuery();

        while (rs.next()) {
            String idPengembalian = rs.getString("id_pengembalian");
            String tanggalPeminjaman = rs.getString("tanggal_peminjaman");
            String tanggalPengembalian = rs.getString("tanggal_pengembalian");
            String status = rs.getString("status");
            String idPegawai = rs.getString("id_pegawai");
            String namaPegawai = rs.getString("nama_pegawai");

            Object[] rowData = {
                idPengembalian, tanggalPeminjaman, tanggalPengembalian, status, idPegawai, namaPegawai
            };
            model.addRow(rowData);
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuPengembalian.class.getName()).log(Level.SEVERE, null, e);
        JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat mencari data:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}

}