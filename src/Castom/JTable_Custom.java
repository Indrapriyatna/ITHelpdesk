package Castom;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class JTable_Custom extends JTable {

    private int selectedRow = -1;

    public JTable_Custom() {
        
        // 🔹 Model tabel default dengan 4 kolom
        DefaultTableModel model = new DefaultTableModel(
                new Object[]{"Title 1", "Title 2", "Title 3", "Title 4"}, 0);
        setModel(model);

        // 🔹 Tambahkan 50 baris kosong agar scrollbar langsung muncul
        for (int i = 0; i < 50; i++) {
            model.addRow(new Object[]{"", "", "", ""});
        }
        
        // Tampilan umum
        setShowHorizontalLines(true);
        setGridColor(new Color(230, 230, 230));
        setRowHeight(40);
        setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        getTableHeader().setReorderingAllowed(false);

        // Kustom header
        getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                TablezHeader header = new TablezHeader(value.toString());
                header.setHorizontalAlignment(JLabel.LEFT);  // teks header rata kiri
                return header;
            }
        });

        
        // Kustom warna isi tabel (zebra + seleksi)
        setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                Component com = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setBorder(noFocusBorder);

                // Warna dasar zebra (putih dan abu muda)
                Color color1 = Color.WHITE;
                Color color2 = new Color(245, 245, 245); // abu muda

                // Gunakan warna berbeda tiap baris (hanya 20 baris pertama)
                if (!isSelected) {
                    if (row < 100) {
                        com.setBackground(row % 2 == 0 ? color1 : color2);
                    } else {
                        com.setBackground(color1); // baris ke-21 ke atas tetap putih
                    }
                    com.setForeground(new Color(80, 80, 80));
                } else {
                    // Warna saat dipilih
                    com.setBackground(new Color(52, 152, 219));
                    com.setForeground(Color.WHITE);
                }
                return com;
            }
        });

        // Klik baris untuk toggle seleksi
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = getSelectedRow();
                if (row == selectedRow) {
                    clearSelection();
                    selectedRow = -1;
                } else {
                    selectedRow = row;
                }
            }
        });
    }

     // ✅ ScrollPane pembungkus tabel (scroll SELALU muncul)
    public JScrollPane getScrollPane() {
        JScrollPane scroll = new JScrollPane(this);
        scroll.setBorder(new EmptyBorder(0, 0, 0, 0));
        scroll.getViewport().setBackground(Color.WHITE);

        // Scrollbar SELALU tampil meskipun tidak ada data
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);

        // Warna scrollbar modern
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.getHorizontalScrollBar().setUnitIncrement(16);

        return scroll;
    }
     
    // Menambahkan baris ke model tabel
    public void addRow(Object[] row) {
        DefaultTableModel model = (DefaultTableModel) getModel();
        model.addRow(row);
    }

    // Kelas header kustom
    private class TablezHeader extends JLabel {
        public TablezHeader(String text) {
            super(text);
            setOpaque(true);
            setBackground(new Color(52, 152, 219)); // Warna background header
            setFont(new Font("Segoe UI", Font.BOLD, 14));
            setForeground(Color.WHITE);
            setBorder(new EmptyBorder(10, 5, 10, 5));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(new Color(200, 200, 200)); // Garis bawah header
            g.drawLine(0, getHeight() - 1, getWidth(), getHeight() - 1);
        }
    }
}
