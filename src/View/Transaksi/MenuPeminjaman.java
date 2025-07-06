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


public final class MenuPeminjaman extends javax.swing.JPanel {
  
    private final Connection conn;
    private String userID;
    private String id_peminjaman;
    
    public MenuPeminjaman(String userID) {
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
        tablePeminjaman = new Castom.JTable_Custom();
        panelAdd = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        btnSave = new Castom.JButtonCustom();
        panelCustom1 = new Castom.PanelCustom();
        txt_ID = new Castom.JtextCustom();
        tglPeminjaman = new com.toedter.calendar.JDateChooser();
        jLabel23 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        txtIdPegawai = new Castom.JtextCustom();
        txtNama = new Castom.JtextCustom();
        txtEmail = new Castom.JtextCustom();
        txtKelamin = new Castom.JtextCustom();
        btnSetPegawai = new javax.swing.JButton();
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
        jLabel29 = new javax.swing.JLabel();
        lbStatus = new javax.swing.JLabel();
        btnUbah = new Castom.JButtonCustom();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabelData = new Castom.JTable_Custom();
        btnDelete = new Castom.JButtonCustom();
        btnCancel = new Castom.JButtonCustom();
        btnCancel2 = new Castom.JButtonCustom();
        jLabel32 = new javax.swing.JLabel();
        txtSN = new Castom.JtextCustom();

        setLayout(new java.awt.CardLayout());

        panelMain.setBackground(new java.awt.Color(255, 255, 255));
        panelMain.setPreferredSize(new java.awt.Dimension(1784, 889));
        panelMain.setLayout(new java.awt.CardLayout());

        panelView.setBackground(new java.awt.Color(255, 255, 255));
        panelView.setPreferredSize(new java.awt.Dimension(1784, 889));

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setText("Data Peminjaman");

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Transaksi > Peminjaman");

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/Peminjaman.png"))); // NOI18N

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/Peminjaman.png"))); // NOI18N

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

        tablePeminjaman.setModel(new javax.swing.table.DefaultTableModel(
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
        tablePeminjaman.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablePeminjamanMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablePeminjaman);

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
                        .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelViewLayout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1566, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(203, Short.MAX_VALUE))
        );
        panelViewLayout.setVerticalGroup(
            panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelViewLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2)
                    .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabel4)
                        .addComponent(jLabel1)))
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
        jLabel5.setText("Tambah Data Peminjaman");

        jLabel6.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 102, 102));
        jLabel6.setText("Transaksi > Peminjaman");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/Peminjaman.png"))); // NOI18N

        jLabel8.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/Peminjaman.png"))); // NOI18N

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
        jLabel23.setText("ID Peminjaman");

        jLabel30.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(102, 102, 102));
        jLabel30.setText("Tanggal Peminjaman");

        javax.swing.GroupLayout panelCustom1Layout = new javax.swing.GroupLayout(panelCustom1);
        panelCustom1.setLayout(panelCustom1Layout);
        panelCustom1Layout.setHorizontalGroup(
            panelCustom1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCustom1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel23)
                .addGap(18, 18, 18)
                .addComponent(txt_ID, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel30)
                .addGap(37, 37, 37)
                .addComponent(tglPeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, 312, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32))
        );
        panelCustom1Layout.setVerticalGroup(
            panelCustom1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelCustom1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelCustom1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(tglPeminjaman, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelCustom1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel23)
                        .addComponent(txt_ID, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel30)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel19.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(102, 102, 102));
        jLabel19.setText("ID Pegawai");

        jLabel20.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(102, 102, 102));
        jLabel20.setText("Nama");

        jLabel21.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(102, 102, 102));
        jLabel21.setText("Email");

        jLabel22.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(102, 102, 102));
        jLabel22.setText("Jenis Kelamin");

        txtIdPegawai.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N

        txtNama.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N

        txtEmail.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N

        txtKelamin.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N

        btnSetPegawai.setText("...");
        btnSetPegawai.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnSetPegawaiMouseClicked(evt);
            }
        });
        btnSetPegawai.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSetPegawaiActionPerformed(evt);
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

        cboStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tersedia", "Dipinjam", "Rusak", "Hilang" }));
        cboStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboStatusActionPerformed(evt);
            }
        });

        jLabel29.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(102, 102, 102));
        jLabel29.setText("Status");

        lbStatus.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        lbStatus.setForeground(new java.awt.Color(102, 102, 102));
        lbStatus.setText("Status");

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

        javax.swing.GroupLayout panelAddLayout = new javax.swing.GroupLayout(panelAdd);
        panelAdd.setLayout(panelAddLayout);
        panelAddLayout.setHorizontalGroup(
            panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAddLayout.createSequentialGroup()
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel7)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelAddLayout.createSequentialGroup()
                                .addGap(5, 5, 5)
                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panelAddLayout.createSequentialGroup()
                                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(panelAddLayout.createSequentialGroup()
                                                .addGap(9, 9, 9)
                                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel20)
                                                    .addComponent(jLabel19)
                                                    .addComponent(jLabel21)
                                                    .addComponent(jLabel22))
                                                .addGap(30, 30, 30))
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createSequentialGroup()
                                                .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)))
                                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(txtIdPegawai, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 349, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(txtKelamin, javax.swing.GroupLayout.PREFERRED_SIZE, 349, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGroup(panelAddLayout.createSequentialGroup()
                                                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addGap(30, 30, 30)
                                                    .addComponent(btnCancel2, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnSetPegawai)
                                        .addGap(18, 18, 18)
                                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addGroup(panelAddLayout.createSequentialGroup()
                                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel24)
                                                    .addComponent(jLabel25)
                                                    .addComponent(jLabel26)
                                                    .addComponent(jLabel27))
                                                .addGap(18, 18, 18)
                                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                    .addGroup(panelAddLayout.createSequentialGroup()
                                                        .addGap(2, 2, 2)
                                                        .addComponent(txtIdPerangkat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                                    .addComponent(txtModel, javax.swing.GroupLayout.PREFERRED_SIZE, 411, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelAddLayout.createSequentialGroup()
                                                        .addGap(1, 1, 1)
                                                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                            .addComponent(txtJenis, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                            .addComponent(txtMerek, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                                            .addGroup(panelAddLayout.createSequentialGroup()
                                                .addComponent(jLabel32)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(txtSN, javax.swing.GroupLayout.PREFERRED_SIZE, 411, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnSetPerangkat)
                                        .addGap(162, 162, 162)
                                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(cboStatus, 0, 344, Short.MAX_VALUE)
                                            .addGroup(panelAddLayout.createSequentialGroup()
                                                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel28)
                                                    .addComponent(jLabel29)
                                                    .addComponent(lbStatus))
                                                .addGap(0, 0, Short.MAX_VALUE)))
                                        .addGap(32, 32, 32))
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
                .addGap(26, 26, 26)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel19)
                        .addComponent(btnSetPegawai, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtIdPerangkat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSetPerangkat, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel24))
                        .addGap(15, 15, 15)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtJenis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel25))
                        .addGap(15, 15, 15)
                        .addComponent(txtMerek, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtModel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel27)))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addComponent(jLabel28)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cboStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel29)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbStatus))
                    .addGroup(panelAddLayout.createSequentialGroup()
                        .addComponent(txtIdPegawai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel20))
                        .addGap(15, 15, 15)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel21)
                            .addComponent(jLabel26))
                        .addGap(15, 15, 15)
                        .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtKelamin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel22))))
                .addGap(15, 15, 15)
                .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtSN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel32))
                    .addGroup(panelAddLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnCancel2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 332, Short.MAX_VALUE)
                .addContainerGap())
        );

        panelMain.add(panelAdd, "card2");

        add(panelMain, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        panelMain.removeAll();
        panelMain.add(panelAdd);
        panelMain.revalidate();
        panelMain.repaint();  
        
        txt_ID.setText(setIDPeminjaman());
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

    private void tablePeminjamanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablePeminjamanMouseClicked
        if(btnTambah.getText().equals("TAMBAH")){
            btnTambah.setText("UBAH");
            btnDelete.setVisible(true);
            
           
        }
        
    }//GEN-LAST:event_tablePeminjamanMouseClicked

    private void txtSearchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyTyped
       searchData();
    }//GEN-LAST:event_txtSearchKeyTyped

    private void txt_IDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_IDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_IDActionPerformed

    private void btnSetPegawaiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSetPegawaiMouseClicked

    }//GEN-LAST:event_btnSetPegawaiMouseClicked

    private void btnSetPegawaiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSetPegawaiActionPerformed
     
        txtIdPegawai.setEnabled(false);
        txtNama.setEnabled(false);
        txtEmail.setEnabled(false);
        txtKelamin.setEnabled(false);
    }//GEN-LAST:event_btnSetPegawaiActionPerformed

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
    public static javax.swing.JButton btnSetPegawai;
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
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lbStatus;
    private javax.swing.JPanel panelAdd;
    private Castom.PanelCustom panelCustom1;
    private javax.swing.JPanel panelMain;
    private javax.swing.JPanel panelView;
    private javax.swing.ButtonGroup rbKelamin;
    private Castom.JTable_Custom tabelData;
    private Castom.JTable_Custom tablePeminjaman;
    private com.toedter.calendar.JDateChooser tglPeminjaman;
    public static Castom.JtextCustom txtEmail;
    public static Castom.JtextCustom txtIdPegawai;
    public static Castom.JtextCustom txtIdPerangkat;
    public static Castom.JtextCustom txtJenis;
    public static Castom.JtextCustom txtKelamin;
    public static Castom.JtextCustom txtMerek;
    public static Castom.JtextCustom txtModel;
    public static Castom.JtextCustom txtNama;
    public static Castom.JtextCustom txtSN;
    private Castom.JtextCustom txtSearch;
    private Castom.JtextCustom txt_ID;
    // End of variables declaration//GEN-END:variables

    private void loadData() {
        getData((DefaultTableModel) tablePeminjaman.getModel());
        btnDelete.setVisible(false);
        
    }
    
    private void loadDataSementara(){
    getDataSementara((DefaultTableModel) tabelData.getModel());
    btnDelete.setVisible(false);
    btnCancel2.setVisible(false);
   
}

    
    private void showPanel(){
        panelMain.removeAll();
        panelMain.add(new MenuPeminjaman(userID));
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
    model.addColumn("ID Peminjaman");
    model.addColumn("Tanggal Peminjaman");
    model.addColumn("Status");
    model.addColumn("ID Pegawai");
    model.addColumn("Nama Pegawai");
   
    tablePeminjaman.setModel(model);
}


  private void getData(DefaultTableModel model) {
    model.setRowCount(0); 

    String sql = "SELECT tk.id_peminjaman, tk.tanggal_peminjaman, " +
                 "tk.status, pg.id_pegawai, pg.nama AS nama_pegawai " +
                 "FROM peminjaman tk " +
                 "INNER JOIN pegawaii pg ON tk.id_pegawai = pg.id_pegawai " +
                 "ORDER BY tk.id_peminjaman ASC";

    try (PreparedStatement st = conn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {

        while (rs.next()) {
            String idPeminjaman = rs.getString("id_peminjaman");
            String tglPeminjaman = rs.getString("tanggal_peminjaman");
            String status = rs.getString("status");
            String idPegawai = rs.getString("id_pegawai");
            String namaPegawai = rs.getString("nama_pegawai");

            Object[] rowData = { idPeminjaman, tglPeminjaman, status, idPegawai, namaPegawai };
            model.addRow(rowData);
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuPeminjaman.class.getName()).log(Level.SEVERE, null, e);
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

            txt_ID.setText(setIDPeminjaman());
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

tablePeminjaman.addMouseListener(new MouseAdapter() {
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

btnSetPegawai.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        setPegawai();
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

  private String setIDPeminjaman() {
    String urutan = null;
    Date now = new Date();
    SimpleDateFormat noFormat = new SimpleDateFormat("yyMM");
    String no = noFormat.format(now);  

    String sql = "SELECT RIGHT(id_peminjaman, 3) AS Nomor " +
                 "FROM peminjaman " +
                 "WHERE id_peminjaman LIKE ? " +
                 "ORDER BY id_peminjaman DESC " +
                 "LIMIT 1";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setString(1, "PJN" + no + "%");

        try (ResultSet rs = st.executeQuery()) {
            if (rs.next()) {
                int nomor = Integer.parseInt(rs.getString("Nomor")) + 1;
                urutan = "PJN" + no + String.format("%03d", nomor);
            } else {
                urutan = "PJN" + no + "001"; // 
            }
        }
    } catch (SQLException e) {
        java.util.logging.Logger.getLogger(MenuPeminjaman.class.getName()).log(Level.SEVERE, null, e);
    }

    return urutan;
}
 private void setTabelModelSementara() {
    DefaultTableModel model = new DefaultTableModel(); // Buat model baru
    model.addColumn("ID");
    model.addColumn("Jenis Perangkat");
    model.addColumn("Merek");
    model.addColumn("Model");
    model.addColumn("Serial Number");
    
    model.addColumn("Status");

    tabelData.setModel(model); // Set ke tabelData yang benar
}



  private void getDataSementara(DefaultTableModel model) {
    model.setRowCount(0); // Bersihkan tabel sebelum isi ulang

    String sql = "SELECT id_perangkat, jenis_perangkat, merek, model, serial_number, status FROM peminjaman_sementara";

    try (PreparedStatement st = conn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {

        while (rs.next()) {
            String idPerangkat = rs.getString("id_perangkat");
            String jenis = rs.getString("jenis_perangkat");
            String merek = rs.getString("merek");
            String modelPerangkat = rs.getString("model");
            String SN = rs.getString("serial_number");
            String status = rs.getString("status");

            Object[] rowData = { idPerangkat, jenis, merek, modelPerangkat, SN, status };
            model.addRow(rowData);
        }

    } catch (SQLException e) {
        Logger.getLogger(MenuPeminjaman.class.getName()).log(Level.SEVERE, null, e);
        JOptionPane.showMessageDialog(null, "Gagal mengambil data sementara:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}



   
 private void setPegawai(){
     boolean closable = true;
        DataPegawai pegawai = new DataPegawai (null, closable);
        pegawai.setVisible(true);
        
        txtIdPegawai.setText(pegawai.getIdPegawai());
        txtNama.setText(pegawai.getNamaPegawai());
        txtEmail.setText(pegawai.getEmail());
        txtKelamin.setText(pegawai.getJenisKelamin());
        
        txtIdPegawai.setEnabled(false);
        txtNama.setEnabled(false);
        txtEmail.setEnabled(false);
        txtKelamin.setEnabled(false);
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
    String status = cboStatus.getSelectedItem() != null ? cboStatus.getSelectedItem().toString() : "";

    // Validasi input
    if (idPerangkat.isEmpty() || jenis.isEmpty() || merek.isEmpty() || model.isEmpty() || SN.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Validasi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        String sql = "INSERT INTO peminjaman_sementara (id_perangkat, jenis_perangkat, merek, model, serial_number, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, idPerangkat);
            st.setString(2, jenis);
            st.setString(3, merek);
            st.setString(4, model);
            st.setString(5, SN);
            st.setString(6, status);

            st.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data sementara berhasil disimpan.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            
            loadDataSementara();
            resetFormPerangkat();

            if (status.equalsIgnoreCase("Dipinjam")) {
                if (btnSave != null) btnSave.requestFocus();
            } else {
                if (btnSetPerangkat != null) btnSetPerangkat.requestFocus();
            }
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuPeminjaman.class.getName()).log(Level.SEVERE, null, e);
        JOptionPane.showMessageDialog(this, "Gagal menyimpan data:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}




private String getStatus(String statusFilter) {
    String status = "";

    try {
        String sql = "SELECT status FROM peminjaman_sementara WHERE status = ?";
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, statusFilter);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                status = rs.getString("status");
            }
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuPeminjaman.class.getName()).log(Level.SEVERE, null, e);
    }

    return status;
}



private void insertData() {
    String idPeminjaman = txt_ID.getText().trim();
    String tglpeminjaman = (tglPeminjaman.getDate() != null)
        ? new SimpleDateFormat("yyyy-MM-dd").format(tglPeminjaman.getDate())
        : "";
    String idPegawai = txtIdPegawai.getText().trim();
    String namaPegawai = txtNama.getText().trim();

    // Validasi dasar
    if (tglpeminjaman.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Validasi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    String status = ""; // akan diambil dari peminjaman_sementara

    try {
        // Ambil status dari peminjaman_sementara
        String ambilStatus = "SELECT DISTINCT status FROM peminjaman_sementara";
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
            
            return;
        }

        // Cek ID duplikat
        String cekSql = "SELECT COUNT(*) FROM peminjaman WHERE id_peminjaman = ?";
        try (PreparedStatement cekSt = conn.prepareStatement(cekSql)) {
            cekSt.setString(1, idPeminjaman);
            ResultSet rs = cekSt.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                JOptionPane.showMessageDialog(this, "ID peminjaman sudah digunakan.", "Duplikat", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        // Insert data ke tabel utama
        String sql = "INSERT INTO peminjaman (id_peminjaman, tanggal_peminjaman, status, id_pegawai, nama_pegawai) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, idPeminjaman);
            st.setString(2, tglpeminjaman);
            st.setString(3, status);
            st.setString(4, idPegawai);
            st.setString(5, namaPegawai);

            int rowInserted = st.executeUpdate();
            if (rowInserted > 0) {
                JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                resetForm();
                getData((DefaultTableModel) tablePeminjaman.getModel(), 0, 10);
                showPanel();
            } else {
                JOptionPane.showMessageDialog(this, "Gagal menyisipkan data.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            }
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuPeminjaman.class.getName()).log(Level.SEVERE, "Error inserting data: ", e);
        JOptionPane.showMessageDialog(this, "Error database: " + e.getMessage(), "Gagal", JOptionPane.ERROR_MESSAGE);
    }
}





private void loadTabelData() {
    DefaultTableModel model = (DefaultTableModel) tabelData.getModel();
    model.setRowCount(0); // Bersihkan data tabel sebelum isi ulang

    String sql = "SELECT id_peminjaman, tanggal_peminjaman, status, id_pegawai, nama_pegawai " +
                 "FROM peminjaman_it ORDER BY id_peminjaman ASC";

    try (PreparedStatement st = conn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {

        while (rs.next()) {
            Object[] row = {
                rs.getString("id_peminjaman"),
                rs.getDate("tanggal_peminjaman"), // Lebih baik pakai rs.getDate untuk tanggal
                rs.getString("status"),
                rs.getString("id_pegawai"),
                rs.getString("nama_pegawai")
            };
            model.addRow(row);
        }

    } catch (SQLException e) {
        Logger.getLogger(MenuPeminjaman.class.getName()).log(Level.SEVERE, null, e);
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
    jLabel5.setText("Perbarui Data Tiket");
    
    btnSetPerangkat.setEnabled(false);
    txtIdPerangkat.setEnabled(false);
    txtJenis.setEnabled(false);
    txtMerek.setEnabled(false);
    txtModel.setEnabled(false);
    

    txtIdPerangkat.setText(tabelData.getValueAt(row, 0).toString());
    txtJenis.setText(tabelData.getValueAt(row, 1).toString());
    txtMerek.setText(tabelData.getValueAt(row, 2).toString());
    txtModel.setText(tabelData.getValueAt(row, 3).toString());
    lbStatus.setText(tabelData.getValueAt(row, 4).toString());
}


   
   private void getData(DefaultTableModel model, int offset, int limit) {
    model.setRowCount(0);

    String sql = "SELECT t.id_peminjaman, t.tanggal_peminjaman, t.status, " +
                 "p.id_pegawai, p.nama AS nama_pegawai " +
                 "FROM peminjaman t " +
                 "INNER JOIN pegawaii p ON t.id_pegawai = p.id_pegawai " +
                 "ORDER BY t.id_peminjaman ASC LIMIT ?, ?";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setInt(1, offset);
        st.setInt(2, limit);

        try (ResultSet rs = st.executeQuery()) {
            while (rs.next()) {
                String idPeminjaman = rs.getString("id_peminjaman");
                String tglPeminjaman = rs.getString("tanggal_peminjaman");
                String status = rs.getString("status");
                String idPegawai = rs.getString("id_pegawai");
                String namaPegawai = rs.getString("nama_pegawai");

                Object[] rowData = {
                    idPeminjaman, tglPeminjaman, status, idPegawai, namaPegawai
                };

                model.addRow(rowData);
            }
        }

    } catch (SQLException e) {
        Logger.getLogger(MenuPeminjaman.class.getName()).log(Level.SEVERE, null, e);
        JOptionPane.showMessageDialog(null, "Gagal mengambil data:\n" + e.getMessage());
    }
}





   private void updateData() {
    String idPerangkat = txtIdPerangkat.getText();
    String status = cboStatus.getSelectedItem() != null ? cboStatus.getSelectedItem().toString() : "";

    if (idPerangkat.isEmpty() || status.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Validasi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        String sql = "UPDATE peminjaman_sementara SET status = ? WHERE id_perangkat = ?";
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
            String sql = "DELETE FROM peminjaman_sementara WHERE id_perangkat=?";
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
            Logger.getLogger(MenuPeminjaman.class.getName()).log(Level.SEVERE, null, e);
        }

        resetFormPerangkat();
        loadDataSementara();
        
    }
}

    
private void deleteDataSementara(){
    try {
         String sql = "DELETE FROM peminjaman_sementara";
            try (PreparedStatement st = conn.prepareStatement(sql)) {
                

                st.executeUpdate();
    }
      
    } catch (Exception e) {
         Logger.getLogger(MenuPeminjaman.class.getName()).log(Level.SEVERE, null, e);
    }
}

  private void searchData() {
    String kataKunci = txtSearch.getText().trim();
    DefaultTableModel model = (DefaultTableModel) tablePeminjaman.getModel();
    model.setRowCount(0); // Bersihkan tabel

    String sql = "SELECT t.id_peminjaman, t.tanggal_peminjaman, t.status, " +
                 "p.id_pegawai, p.nama AS nama_pegawai " +
                 "FROM peminjaman t " +
                 "INNER JOIN pegawai p ON t.id_pegawai = p.id_pegawai " +
                 "WHERE t.id_peminjaman LIKE ? OR t.tanggal_peminjaman LIKE ? OR p.nama LIKE ?";

    try (PreparedStatement st = conn.prepareStatement(sql)) {
        st.setString(1, "%" + kataKunci + "%");
        st.setString(2, "%" + kataKunci + "%");
        st.setString(3, "%" + kataKunci + "%");

        ResultSet rs = st.executeQuery();

        while (rs.next()) {
            String idPeminjaman = rs.getString("id_peminjaman");
            String tanggalPeminjaman = rs.getString("tanggal_peminjaman");
            String status = rs.getString("status");
            String idPegawai = rs.getString("id_pegawai");
            String namaPegawai = rs.getString("nama_pegawai");

            Object[] rowData = {
                idPeminjaman, tanggalPeminjaman, status, idPegawai, namaPegawai
            };
            model.addRow(rowData);
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuPeminjaman.class.getName()).log(Level.SEVERE, null, e);
        JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat mencari data:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}








 }