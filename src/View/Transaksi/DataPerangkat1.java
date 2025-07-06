
package View.Transaksi;

import View.Master.MenuKategorii;
import config.Database;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class DataPerangkat1 extends javax.swing.JDialog {
private final Connection conn;
    
private String idPerangkat;
private String jenisPerangkat;
private String merek;
private String model;
private String serialNumber;

    public String getidPerangkat() {
        return idPerangkat;
    }

    public String getjenisPerangkat() {
        return jenisPerangkat;
    }

    public String getmerek() {
        return merek;
    }

    public String getmodel() {
        return model;
    }
    
    public String getserialNumber() {
        return serialNumber;
    }
    

public DataPerangkat1(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
       
       conn = Database.getConnection();
       setTabelModel();
       loadData();
       actionButton();
    
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelView = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtSerch = new Castom.JtextCustom();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelData = new Castom.JTable_Custom();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        panelView.setBackground(new java.awt.Color(255, 255, 255));
        panelView.setPreferredSize(new java.awt.Dimension(1784, 889));

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setText("Data Pegawai");

        jLabel4.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(102, 102, 102));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/kategori.png"))); // NOI18N

        txtSerch.setText("Search");
        txtSerch.setFont(new java.awt.Font("SansSerif", 2, 18)); // NOI18N
        txtSerch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSerchActionPerformed(evt);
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
        jScrollPane1.setViewportView(tabelData);

        javax.swing.GroupLayout panelViewLayout = new javax.swing.GroupLayout(panelView);
        panelView.setLayout(panelViewLayout);
        panelViewLayout.setHorizontalGroup(
            panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelViewLayout.createSequentialGroup()
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel1))
                    .addGroup(panelViewLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtSerch, javax.swing.GroupLayout.PREFERRED_SIZE, 746, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 746, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        panelViewLayout.setVerticalGroup(
            panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelViewLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jLabel1))
                .addGap(20, 20, 20)
                .addComponent(txtSerch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 642, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelView, javax.swing.GroupLayout.PREFERRED_SIZE, 789, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelView, javax.swing.GroupLayout.PREFERRED_SIZE, 783, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtSerchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSerchActionPerformed

    }//GEN-LAST:event_txtSerchActionPerformed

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
            java.util.logging.Logger.getLogger(DataPerangkat1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DataPerangkat1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DataPerangkat1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DataPerangkat1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                DataPerangkat1 dialog = new DataPerangkat1(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelView;
    private Castom.JTable_Custom tabelData;
    private Castom.JtextCustom txtSerch;
    // End of variables declaration//GEN-END:variables

private void loadData() {
        getData((DefaultTableModel) tabelData.getModel());
        
    }
    
    
    private void setTabelModel() {
    DefaultTableModel model = new DefaultTableModel();
    
    model.addColumn("ID");
    model.addColumn("Jenis Perangkat");
    model.addColumn("Merek");
    model.addColumn("Model");
    model.addColumn("Serial Number");
    
    tabelData.setModel(model);
   }
    
    private void actionButton(){
        txtSerch.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent ke) {
                searchData();
            }
        });
        
        tabelData.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me) {
                pilihData();
            }
        });
    }
    
    
    
    private void getData(DefaultTableModel model) {
    model.setRowCount(0); // Kosongkan tabel sebelum load data

    String sql = "SELECT * FROM perangkat_it";

    try (PreparedStatement st = conn.prepareStatement(sql);
         ResultSet rs = st.executeQuery()) {

        while (rs.next()) {
            String id = rs.getString("id_perangkat");
            String jenisPerangkat = rs.getString("jenis_perangkat");
            String merek = rs.getString("merek");
            String modelPerangkat = rs.getString("model");
            String SN = rs.getString("serial_number");

            Object[] rowData = {
                id, jenisPerangkat, merek, modelPerangkat, SN
            };

            model.addRow(rowData);
        }

    } catch (SQLException e) {
        Logger.getLogger(MenuKategorii.class.getName()).log(Level.SEVERE, null, e);
      
    }
}

   
    private void searchData() {
    String kataKunci = txtSerch.getText().trim();

    DefaultTableModel model = (DefaultTableModel) tabelData.getModel();
    model.setRowCount(0); // Hapus data tabel sebelum isi ulang hasil pencarian

    try {
        String sql = "SELECT * FROM Perangkat_it WHERE id_perangkat LIKE ? OR jenis_perangkat LIKE ? OR merek LIKE ?";
        try (PreparedStatement st = conn.prepareStatement(sql)) {
            st.setString(1, "%" + kataKunci + "%");
            st.setString(2, "%" + kataKunci + "%");
            st.setString(3, "%" + kataKunci + "%");

            ResultSet rs = st.executeQuery();

            while (rs.next()) {
                String idPerangkat    = rs.getString("id_perangkat");
                String jenisPerangkat = rs.getString("jenis_perangkat");
                String merek          = rs.getString("merek");
                String modelPerangkat = rs.getString("model");
                String SN             = rs.getString("serial_number");

                Object[] rowData = {
                    idPerangkat,
                    jenisPerangkat,
                    merek,
                    modelPerangkat,
                    SN
                };

                model.addRow(rowData);
            }
        }
    } catch (SQLException e) {
        Logger.getLogger(MenuKategorii.class.getName()).log(Level.SEVERE, null, e);
        JOptionPane.showMessageDialog(null, "Gagal mencari data:\n" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}

     
     private void pilihData() {
    int row = tabelData.getSelectedRow();

     idPerangkat = tabelData.getValueAt(row, 0).toString();
     jenisPerangkat  = tabelData.getValueAt(row, 1).toString(); 
     merek = tabelData.getValueAt(row, 2).toString();
     model = tabelData.getValueAt(row, 3).toString();
     serialNumber = tabelData.getValueAt(row, 4).toString();
    dispose();
}

  
}