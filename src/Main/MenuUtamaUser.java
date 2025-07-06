package Main;

import View.FormLogin;
import View.Laporan.LaporanPegawaii;
import View.Laporan.LaporanPeminjaman;
import View.Laporan.LaporanPengembalian;
import View.Laporan.LaporanTiket;
import View.MenuDashboard;
import View.Master.MenuKategorii;
import View.Master.MenuPegawaii;
import View.Master.MenuPengguna;
import View.Master.MenuPerangkatt;
import View.Transaksi.MenuPeminjaman;
import View.Transaksi.MenuPengembalian;
import View.Transaksi.MenuTikett;
import config.Database;
import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class MenuUtamaUser extends javax.swing.JFrame {
    Connection conn;
    int xx, xy;
    private String userRole;
    private String userID;

    public MenuUtamaUser() {
        this("user"); // Default ke role "user" jika tidak ada parameter
    }

    public String getUserID() {
        return userID;
    }

    public MenuUtamaUser(String role) {
        this.userRole = role;
        initComponents();
        
        conn = Database.getConnection();
        if (conn == null) {
            JOptionPane.showMessageDialog(this, "Koneksi database gagal!", "Error", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }

        // Ambil userID dari database berdasarkan username (misalnya dari sesi login)
        fetchUserIDFromDatabase();
        
        pn_utama.removeAll();
        pn_utama.add(new MenuDashboard());
        pn_utama.repaint();
        pn_utama.revalidate();
        setAccessControl();
    }

    private void fetchUserIDFromDatabase() {
        // Asumsi username disimpan di sesi atau dilewatkan dari FormLogin
        // Untuk contoh, kita gunakan username statis "user1" (ganti dengan logika sesi Anda)
        String username = "user1"; // Ganti dengan mekanisme sesi yang sesuai
        String sql = "SELECT user_id FROM users WHERE username = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, username);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                this.userID = rs.getString("user_id");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error fetching user ID: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void setAccessControl() {
        if ("user".equals(userRole)) {
            // Disable Master Data menus (khusus untuk user)
            pn_btnLaporanTiket.setEnabled(false);
            pn_btnLaporanPeminjaman.setEnabled(false);
        }
        // Admin role gets full access, no need to disable anything
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        pn_kiri = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        pn_btndashboard = new javax.swing.JPanel();
        pn_line = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        btnDashboard = new javax.swing.JLabel();
        Transaksi = new javax.swing.JLabel();
        pn_btntiket = new javax.swing.JPanel();
        pn_line4 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        btnTiket = new javax.swing.JLabel();
        pn_btnpengembalian = new javax.swing.JPanel();
        pn_line5 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        btn_pengembalian = new javax.swing.JLabel();
        pn_btnpeminjaman = new javax.swing.JPanel();
        pn_line6 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        btn_peminjaman = new javax.swing.JLabel();
        Laporan = new javax.swing.JLabel();
        pn_btnLaporanTiket = new javax.swing.JPanel();
        pn_line7 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        btn_laporantiket = new javax.swing.JLabel();
        pn_btnLaporanPengembalian = new javax.swing.JPanel();
        pn_line11 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        btn_laporanpengembalian = new javax.swing.JLabel();
        pn_btnLaporanPeminjaman = new javax.swing.JPanel();
        pn_line8 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        btn_laporanpeminjaman = new javax.swing.JLabel();
        jButtonCustom5 = new Castom.JButtonCustom();
        pn_kanan = new javax.swing.JPanel();
        jPGradienpane1 = new JPpanelGradien.JPGradienpane();
        pn_dasar = new javax.swing.JPanel();
        pn_utama = new javax.swing.JPanel();

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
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
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        pn_kiri.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/IT Helpdesk icon.png"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("  IT Helpdesk");

        pn_btndashboard.setBackground(new java.awt.Color(255, 255, 255));
        pn_btndashboard.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pn_btndashboardMouseClicked(evt);
            }
        });

        pn_line.setBackground(new java.awt.Color(255, 255, 255));
        pn_line.setPreferredSize(new java.awt.Dimension(5, 35));

        javax.swing.GroupLayout pn_lineLayout = new javax.swing.GroupLayout(pn_line);
        pn_line.setLayout(pn_lineLayout);
        pn_lineLayout.setHorizontalGroup(
            pn_lineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        pn_lineLayout.setVerticalGroup(
            pn_lineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/dashboard (1).png"))); // NOI18N

        btnDashboard.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnDashboard.setForeground(new java.awt.Color(102, 102, 102));
        btnDashboard.setText(" Dashboard");
        btnDashboard.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnDashboardMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnDashboardMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnDashboardMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_btndashboardLayout = new javax.swing.GroupLayout(pn_btndashboard);
        pn_btndashboard.setLayout(pn_btndashboardLayout);
        pn_btndashboardLayout.setHorizontalGroup(
            pn_btndashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_btndashboardLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(pn_line, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
                .addComponent(btnDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10))
        );
        pn_btndashboardLayout.setVerticalGroup(
            pn_btndashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_btndashboardLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pn_btndashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pn_line, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                    .addGroup(pn_btndashboardLayout.createSequentialGroup()
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(btnDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10))
        );

        Transaksi.setForeground(new java.awt.Color(153, 153, 153));
        Transaksi.setText("TRANSAKSI");

        pn_btntiket.setBackground(new java.awt.Color(255, 255, 255));

        pn_line4.setBackground(new java.awt.Color(255, 255, 255));
        pn_line4.setPreferredSize(new java.awt.Dimension(5, 35));

        javax.swing.GroupLayout pn_line4Layout = new javax.swing.GroupLayout(pn_line4);
        pn_line4.setLayout(pn_line4Layout);
        pn_line4Layout.setHorizontalGroup(
            pn_line4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        pn_line4Layout.setVerticalGroup(
            pn_line4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/tiket.png"))); // NOI18N

        btnTiket.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnTiket.setForeground(new java.awt.Color(102, 102, 102));
        btnTiket.setText("Tiket Helpdesk");
        btnTiket.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnTiketMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnTiketMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnTiketMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_btntiketLayout = new javax.swing.GroupLayout(pn_btntiket);
        pn_btntiket.setLayout(pn_btntiketLayout);
        pn_btntiketLayout.setHorizontalGroup(
            pn_btntiketLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_btntiketLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(pn_line4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addGap(18, 18, 18)
                .addComponent(btnTiket, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10))
        );
        pn_btntiketLayout.setVerticalGroup(
            pn_btntiketLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_btntiketLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pn_btntiketLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pn_line4, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                    .addGroup(pn_btntiketLayout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(btnTiket, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10))
        );

        pn_btnpengembalian.setBackground(new java.awt.Color(255, 255, 255));

        pn_line5.setBackground(new java.awt.Color(255, 255, 255));
        pn_line5.setPreferredSize(new java.awt.Dimension(5, 35));

        javax.swing.GroupLayout pn_line5Layout = new javax.swing.GroupLayout(pn_line5);
        pn_line5.setLayout(pn_line5Layout);
        pn_line5Layout.setHorizontalGroup(
            pn_line5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        pn_line5Layout.setVerticalGroup(
            pn_line5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/pengembalian.png"))); // NOI18N

        btn_pengembalian.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btn_pengembalian.setForeground(new java.awt.Color(102, 102, 102));
        btn_pengembalian.setText("Pengembalian Perangkat");
        btn_pengembalian.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_pengembalianMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn_pengembalianMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn_pengembalianMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_btnpengembalianLayout = new javax.swing.GroupLayout(pn_btnpengembalian);
        pn_btnpengembalian.setLayout(pn_btnpengembalianLayout);
        pn_btnpengembalianLayout.setHorizontalGroup(
            pn_btnpengembalianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_btnpengembalianLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(pn_line5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel11)
                .addGap(18, 18, 18)
                .addComponent(btn_pengembalian, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10))
        );
        pn_btnpengembalianLayout.setVerticalGroup(
            pn_btnpengembalianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_btnpengembalianLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pn_btnpengembalianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pn_line5, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                    .addGroup(pn_btnpengembalianLayout.createSequentialGroup()
                        .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(btn_pengembalian, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10))
        );

        pn_btnpeminjaman.setBackground(new java.awt.Color(255, 255, 255));

        pn_line6.setBackground(new java.awt.Color(255, 255, 255));
        pn_line6.setPreferredSize(new java.awt.Dimension(5, 35));

        javax.swing.GroupLayout pn_line6Layout = new javax.swing.GroupLayout(pn_line6);
        pn_line6.setLayout(pn_line6Layout);
        pn_line6Layout.setHorizontalGroup(
            pn_line6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        pn_line6Layout.setVerticalGroup(
            pn_line6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/Peminjaman.png"))); // NOI18N

        btn_peminjaman.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btn_peminjaman.setForeground(new java.awt.Color(102, 102, 102));
        btn_peminjaman.setText("Peminjaman Perangkat");
        btn_peminjaman.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_peminjamanMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn_peminjamanMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn_peminjamanMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_btnpeminjamanLayout = new javax.swing.GroupLayout(pn_btnpeminjaman);
        pn_btnpeminjaman.setLayout(pn_btnpeminjamanLayout);
        pn_btnpeminjamanLayout.setHorizontalGroup(
            pn_btnpeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_btnpeminjamanLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(pn_line6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel13)
                .addGap(18, 18, 18)
                .addComponent(btn_peminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10))
        );
        pn_btnpeminjamanLayout.setVerticalGroup(
            pn_btnpeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_btnpeminjamanLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pn_btnpeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pn_line6, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                    .addGroup(pn_btnpeminjamanLayout.createSequentialGroup()
                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(btn_peminjaman, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10))
        );

        Laporan.setForeground(new java.awt.Color(153, 153, 153));
        Laporan.setText("LAPORAN");

        pn_btnLaporanTiket.setBackground(new java.awt.Color(255, 255, 255));

        pn_line7.setBackground(new java.awt.Color(255, 255, 255));
        pn_line7.setPreferredSize(new java.awt.Dimension(5, 35));

        javax.swing.GroupLayout pn_line7Layout = new javax.swing.GroupLayout(pn_line7);
        pn_line7.setLayout(pn_line7Layout);
        pn_line7Layout.setHorizontalGroup(
            pn_line7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        pn_line7Layout.setVerticalGroup(
            pn_line7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/laporantiket.png"))); // NOI18N

        btn_laporantiket.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btn_laporantiket.setForeground(new java.awt.Color(102, 102, 102));
        btn_laporantiket.setText("Laporan Tiket");
        btn_laporantiket.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_laporantiketMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn_laporantiketMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn_laporantiketMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_btnLaporanTiketLayout = new javax.swing.GroupLayout(pn_btnLaporanTiket);
        pn_btnLaporanTiket.setLayout(pn_btnLaporanTiketLayout);
        pn_btnLaporanTiketLayout.setHorizontalGroup(
            pn_btnLaporanTiketLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_btnLaporanTiketLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(pn_line7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel12)
                .addGap(18, 18, 18)
                .addComponent(btn_laporantiket, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10))
        );
        pn_btnLaporanTiketLayout.setVerticalGroup(
            pn_btnLaporanTiketLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_btnLaporanTiketLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pn_btnLaporanTiketLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pn_line7, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                    .addGroup(pn_btnLaporanTiketLayout.createSequentialGroup()
                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(btn_laporantiket, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10))
        );

        pn_btnLaporanPengembalian.setBackground(new java.awt.Color(255, 255, 255));

        pn_line11.setBackground(new java.awt.Color(255, 255, 255));
        pn_line11.setPreferredSize(new java.awt.Dimension(5, 35));

        javax.swing.GroupLayout pn_line11Layout = new javax.swing.GroupLayout(pn_line11);
        pn_line11.setLayout(pn_line11Layout);
        pn_line11Layout.setHorizontalGroup(
            pn_line11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        pn_line11Layout.setVerticalGroup(
            pn_line11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/LaPengembalian.png"))); // NOI18N

        btn_laporanpengembalian.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btn_laporanpengembalian.setForeground(new java.awt.Color(102, 102, 102));
        btn_laporanpengembalian.setText("Laporan Pengembalian");
        btn_laporanpengembalian.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_laporanpengembalianMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn_laporanpengembalianMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn_laporanpengembalianMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_btnLaporanPengembalianLayout = new javax.swing.GroupLayout(pn_btnLaporanPengembalian);
        pn_btnLaporanPengembalian.setLayout(pn_btnLaporanPengembalianLayout);
        pn_btnLaporanPengembalianLayout.setHorizontalGroup(
            pn_btnLaporanPengembalianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_btnLaporanPengembalianLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(pn_line11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel18)
                .addGap(18, 18, 18)
                .addComponent(btn_laporanpengembalian, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10))
        );
        pn_btnLaporanPengembalianLayout.setVerticalGroup(
            pn_btnLaporanPengembalianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_btnLaporanPengembalianLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pn_btnLaporanPengembalianLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pn_line11, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                    .addGroup(pn_btnLaporanPengembalianLayout.createSequentialGroup()
                        .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(btn_laporanpengembalian, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10))
        );

        pn_btnLaporanPeminjaman.setBackground(new java.awt.Color(255, 255, 255));

        pn_line8.setBackground(new java.awt.Color(255, 255, 255));
        pn_line8.setPreferredSize(new java.awt.Dimension(5, 35));

        javax.swing.GroupLayout pn_line8Layout = new javax.swing.GroupLayout(pn_line8);
        pn_line8.setLayout(pn_line8Layout);
        pn_line8Layout.setHorizontalGroup(
            pn_line8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        pn_line8Layout.setVerticalGroup(
            pn_line8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/Lpeminjaman.png"))); // NOI18N

        btn_laporanpeminjaman.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btn_laporanpeminjaman.setForeground(new java.awt.Color(102, 102, 102));
        btn_laporanpeminjaman.setText("Laporan Peminjaman");
        btn_laporanpeminjaman.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_laporanpeminjamanMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn_laporanpeminjamanMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn_laporanpeminjamanMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_btnLaporanPeminjamanLayout = new javax.swing.GroupLayout(pn_btnLaporanPeminjaman);
        pn_btnLaporanPeminjaman.setLayout(pn_btnLaporanPeminjamanLayout);
        pn_btnLaporanPeminjamanLayout.setHorizontalGroup(
            pn_btnLaporanPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_btnLaporanPeminjamanLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(pn_line8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel16)
                .addGap(18, 18, 18)
                .addComponent(btn_laporanpeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10))
        );
        pn_btnLaporanPeminjamanLayout.setVerticalGroup(
            pn_btnLaporanPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_btnLaporanPeminjamanLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pn_btnLaporanPeminjamanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pn_line8, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                    .addGroup(pn_btnLaporanPeminjamanLayout.createSequentialGroup()
                        .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(btn_laporanpeminjaman, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10))
        );

        jButtonCustom5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/close.png"))); // NOI18N
        jButtonCustom5.setText("Logout");
        jButtonCustom5.setFillClick(new java.awt.Color(153, 0, 51));
        jButtonCustom5.setFillOriginal(new java.awt.Color(255, 0, 51));
        jButtonCustom5.setFillOver(new java.awt.Color(204, 0, 51));
        jButtonCustom5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonCustom5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pn_kiriLayout = new javax.swing.GroupLayout(pn_kiri);
        pn_kiri.setLayout(pn_kiriLayout);
        pn_kiriLayout.setHorizontalGroup(
            pn_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_kiriLayout.createSequentialGroup()
                .addGroup(pn_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pn_kiriLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(pn_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pn_kiriLayout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(20, 20, 20)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(pn_btndashboard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(pn_kiriLayout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addComponent(jButtonCustom5, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(23, 23, 23))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_kiriLayout.createSequentialGroup()
                .addGroup(pn_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pn_btntiket, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pn_kiriLayout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addComponent(Transaksi))
                    .addComponent(pn_btnLaporanTiket, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pn_btnLaporanPeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pn_kiriLayout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(Laporan))
                    .addComponent(pn_btnLaporanPengembalian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pn_btnpeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pn_btnpengembalian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        pn_kiriLayout.setVerticalGroup(
            pn_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_kiriLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(pn_kiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(18, 18, 18)
                .addComponent(pn_btndashboard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Transaksi)
                .addGap(15, 15, 15)
                .addComponent(pn_btntiket, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(pn_btnpeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(pn_btnpengembalian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Laporan)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pn_btnLaporanTiket, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pn_btnLaporanPeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pn_btnLaporanPengembalian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 410, Short.MAX_VALUE)
                .addComponent(jButtonCustom5, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );

        getContentPane().add(pn_kiri, java.awt.BorderLayout.LINE_START);

        pn_kanan.setBackground(new java.awt.Color(255, 255, 255));
        pn_kanan.setLayout(new java.awt.BorderLayout());

        jPGradienpane1.setColorEnd(new java.awt.Color(102, 204, 255));
        jPGradienpane1.setColorStart(new java.awt.Color(0, 102, 153));

        javax.swing.GroupLayout jPGradienpane1Layout = new javax.swing.GroupLayout(jPGradienpane1);
        jPGradienpane1.setLayout(jPGradienpane1Layout);
        jPGradienpane1Layout.setHorizontalGroup(
            jPGradienpane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1113, Short.MAX_VALUE)
        );
        jPGradienpane1Layout.setVerticalGroup(
            jPGradienpane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 70, Short.MAX_VALUE)
        );

        pn_kanan.add(jPGradienpane1, java.awt.BorderLayout.PAGE_START);

        pn_dasar.setBackground(new java.awt.Color(250, 250, 250));

        pn_utama.setBackground(new java.awt.Color(255, 255, 255));
        pn_utama.setPreferredSize(new java.awt.Dimension(1136, 692));
        pn_utama.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout pn_dasarLayout = new javax.swing.GroupLayout(pn_dasar);
        pn_dasar.setLayout(pn_dasarLayout);
        pn_dasarLayout.setHorizontalGroup(
            pn_dasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_dasarLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pn_utama, javax.swing.GroupLayout.DEFAULT_SIZE, 1073, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );
        pn_dasarLayout.setVerticalGroup(
            pn_dasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_dasarLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pn_utama, javax.swing.GroupLayout.DEFAULT_SIZE, 933, Short.MAX_VALUE)
                .addGap(20, 20, 20))
        );

        pn_kanan.add(pn_dasar, java.awt.BorderLayout.CENTER);

        getContentPane().add(pn_kanan, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnDashboardMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnDashboardMouseEntered
        pn_btndashboard.setBackground(new Color(250, 250, 250 ));
        pn_line.setBackground(new Color(0, 102, 153));
    }//GEN-LAST:event_btnDashboardMouseEntered

    private void btnDashboardMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnDashboardMouseExited
         pn_btndashboard.setBackground(new Color(255, 255, 255 ));
         pn_line.setBackground(new Color(255, 255, 255));
    }//GEN-LAST:event_btnDashboardMouseExited

    private void btnDashboardMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnDashboardMouseClicked
        pn_btndashboard.setBackground(new Color(240, 240, 240 ));
        pn_line.setBackground(new Color(0, 102, 153));
        
        pn_utama.removeAll();
        pn_utama.add(new MenuDashboard());
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_btnDashboardMouseClicked

    private void formMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMousePressed
        xx = evt.getX();
       xy = evt.getY();
    }//GEN-LAST:event_formMousePressed

    private void formMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseDragged
        int x = evt.getXOnScreen();
        int y = evt.getYOnScreen();
        this.setLocation(x - xx, y - xy);
    }//GEN-LAST:event_formMouseDragged

    private void btnTiketMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnTiketMouseClicked
      
        pn_btntiket.setBackground(new Color(240, 240, 240 ));
        pn_line4.setBackground(new Color(0, 102, 153));
         
        pn_utama.removeAll();
        pn_utama.add(new MenuTikett(getUserID()));
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_btnTiketMouseClicked

    private void btnTiketMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnTiketMouseEntered
        
        pn_btntiket.setBackground(new Color(250, 250, 250 ));
        pn_line4.setBackground(new Color(0, 102, 153));
    }//GEN-LAST:event_btnTiketMouseEntered

    private void btnTiketMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnTiketMouseExited
        
        pn_btntiket.setBackground(new Color(255, 255, 255 ));
        pn_line4.setBackground(new Color(255, 255, 255));
    }//GEN-LAST:event_btnTiketMouseExited

    private void btn_pengembalianMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_pengembalianMouseClicked
        pn_btnpengembalian.setBackground(new Color(240, 240, 240 ));
        pn_line5.setBackground(new Color(0, 102, 153));
         
        pn_utama.removeAll();
        pn_utama.add(new MenuPengembalian(userID));
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_btn_pengembalianMouseClicked

    private void btn_pengembalianMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_pengembalianMouseEntered
       pn_btnpengembalian.setBackground(new Color(250, 250, 250 ));
         pn_line5.setBackground(new Color(0, 102, 153));
    }//GEN-LAST:event_btn_pengembalianMouseEntered

    private void btn_pengembalianMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_pengembalianMouseExited
      pn_btnpengembalian.setBackground(new Color(255, 255, 255 ));
         pn_line5.setBackground(new Color(255, 255, 255));
    }//GEN-LAST:event_btn_pengembalianMouseExited

    private void btn_laporantiketMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_laporantiketMouseClicked
        // TODO add your handling code here:
               pn_btnLaporanTiket.setBackground(new Color(240, 240, 240 ));
        pn_line7.setBackground(new Color(0, 102, 153));
         
        pn_utama.removeAll();
        pn_utama.add(new LaporanTiket(userID));
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_btn_laporantiketMouseClicked

    private void btn_laporantiketMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_laporantiketMouseEntered
        // TODO add your handling code here:
               pn_btnLaporanTiket.setBackground(new Color(250, 250, 250 ));
         pn_line7.setBackground(new Color(0, 102, 153));
    }//GEN-LAST:event_btn_laporantiketMouseEntered

    private void btn_laporantiketMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_laporantiketMouseExited
        // TODO add your handling code here:
        pn_btnLaporanTiket.setBackground(new Color(255, 255, 255 ));
         pn_line7.setBackground(new Color(255, 255, 255));
    }//GEN-LAST:event_btn_laporantiketMouseExited

    private void btn_laporanpeminjamanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_laporanpeminjamanMouseClicked
        // TODO add your handling code here:
                pn_btnLaporanPeminjaman.setBackground(new Color(240, 240, 240 ));
        pn_line8.setBackground(new Color(0, 102, 153));
         
        pn_utama.removeAll();
        pn_utama.add(new LaporanPeminjaman(userID));
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_btn_laporanpeminjamanMouseClicked

    private void btn_laporanpeminjamanMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_laporanpeminjamanMouseEntered
        // TODO add your handling code here:
        pn_btnLaporanPeminjaman.setBackground(new Color(250, 250, 250 ));
         pn_line8.setBackground(new Color(0, 102, 153));
    }//GEN-LAST:event_btn_laporanpeminjamanMouseEntered

    private void btn_laporanpeminjamanMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_laporanpeminjamanMouseExited
        // TODO add your handling code here:
          pn_btnLaporanPeminjaman.setBackground(new Color(255, 255, 255 ));
         pn_line8.setBackground(new Color(255, 255, 255));
    }//GEN-LAST:event_btn_laporanpeminjamanMouseExited

    private void pn_btndashboardMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pn_btndashboardMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_pn_btndashboardMouseClicked

    private void jButtonCustom5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonCustom5ActionPerformed
        // TODO add your handling code here:
        this.dispose();
    
    // Membuka kembali LoginForm
    FormLogin login = new FormLogin();
    login.setVisible(true);
    }//GEN-LAST:event_jButtonCustom5ActionPerformed

    private void btn_peminjamanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_peminjamanMouseClicked
        pn_btnpeminjaman.setBackground(new Color(240, 240, 240 ));
        pn_line6.setBackground(new Color(0, 102, 153));
         
        pn_utama.removeAll();
        pn_utama.add(new MenuPeminjaman(getUserID()));
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_btn_peminjamanMouseClicked

    private void btn_peminjamanMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_peminjamanMouseEntered
         pn_btnpeminjaman.setBackground(new Color(250, 250, 250 ));
        pn_line6.setBackground(new Color(0, 102, 153));
      
                                     
    }//GEN-LAST:event_btn_peminjamanMouseEntered

    private void btn_peminjamanMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_peminjamanMouseExited
     pn_btnpeminjaman.setBackground(new Color(255, 255, 255 ));
        pn_line6.setBackground(new Color(255, 255, 255));
    }//GEN-LAST:event_btn_peminjamanMouseExited

    private void btn_laporanpengembalianMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_laporanpengembalianMouseClicked
             pn_btnLaporanPengembalian.setBackground(new Color(240, 240, 240 ));
        pn_line11.setBackground(new Color(0, 102, 153));
         
        pn_utama.removeAll();
        pn_utama.add(new LaporanPengembalian(getUserID()));
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_btn_laporanpengembalianMouseClicked

    private void btn_laporanpengembalianMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_laporanpengembalianMouseEntered
      
        pn_btnLaporanPengembalian.setBackground(new Color(250, 250, 250 ));
        pn_line11.setBackground(new Color(0, 102, 153));
      
    }//GEN-LAST:event_btn_laporanpengembalianMouseEntered

    private void btn_laporanpengembalianMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_laporanpengembalianMouseExited
       pn_btnLaporanPengembalian.setBackground(new Color(255, 255, 255 ));
        pn_line11.setBackground(new Color(255, 255, 255));
    }//GEN-LAST:event_btn_laporanpengembalianMouseExited

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        pn_utama.removeAll();
        pn_utama.add(new MenuDashboard());
        pn_utama.repaint();
        pn_utama.revalidate();
    }//GEN-LAST:event_formWindowOpened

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
            java.util.logging.Logger.getLogger(MenuUtamaUser.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MenuUtamaUser.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MenuUtamaUser.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MenuUtamaUser.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MenuUtamaUser("admin").setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Laporan;
    private javax.swing.JLabel Transaksi;
    private javax.swing.JLabel btnDashboard;
    private javax.swing.JLabel btnTiket;
    private javax.swing.JLabel btn_laporanpeminjaman;
    private javax.swing.JLabel btn_laporanpengembalian;
    private javax.swing.JLabel btn_laporantiket;
    private javax.swing.JLabel btn_peminjaman;
    private javax.swing.JLabel btn_pengembalian;
    private Castom.JButtonCustom jButtonCustom5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private JPpanelGradien.JPGradienpane jPGradienpane1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel pn_btnLaporanPeminjaman;
    private javax.swing.JPanel pn_btnLaporanPengembalian;
    private javax.swing.JPanel pn_btnLaporanTiket;
    private javax.swing.JPanel pn_btndashboard;
    private javax.swing.JPanel pn_btnpeminjaman;
    private javax.swing.JPanel pn_btnpengembalian;
    private javax.swing.JPanel pn_btntiket;
    private javax.swing.JPanel pn_dasar;
    private javax.swing.JPanel pn_kanan;
    private javax.swing.JPanel pn_kiri;
    private javax.swing.JPanel pn_line;
    private javax.swing.JPanel pn_line11;
    private javax.swing.JPanel pn_line4;
    private javax.swing.JPanel pn_line5;
    private javax.swing.JPanel pn_line6;
    private javax.swing.JPanel pn_line7;
    private javax.swing.JPanel pn_line8;
    private javax.swing.JPanel pn_utama;
    // End of variables declaration//GEN-END:variables
}
