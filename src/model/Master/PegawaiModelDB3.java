package model.Master;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PegawaiModelDB3 extends AbstractTableModel {

    private final List<String> columnNames = new ArrayList<>(Arrays.asList(
        "ID", "Nama Pegawai", "Jenis Kelamin", "Jabatan", "No Telp", "Alamat", "Tanggal Bergabung"
    ));

    private final List<List<Object>> data = new ArrayList<>();

    // Tambahan untuk kemudahan pemanggilan
    public void addRow(Object... values) {
        if (values.length != columnNames.size()) {
            throw new IllegalArgumentException("Jumlah kolom tidak sesuai (" + values.length + " != " + columnNames.size() + ")");
        }
        List<Object> row = new ArrayList<>(Arrays.asList(values));
        data.add(row);
        fireTableRowsInserted(data.size() - 1, data.size() - 1);
    }

    public void addRow(List<Object> rowData) {
        if (rowData.size() != columnNames.size()) {
            throw new IllegalArgumentException("Row data size must match column count: " + columnNames.size());
        }
        data.add(new ArrayList<>(rowData));
        fireTableRowsInserted(data.size() - 1, data.size() - 1);
    }

    public void removeRow(int rowIndex) {
        if (rowIndex >= 0 && rowIndex < data.size()) {
            data.remove(rowIndex);
            fireTableRowsDeleted(rowIndex, rowIndex);
        }
    }

    public void removeAllRows() {
        int rows = getRowCount();
        if (rows > 0) {
            data.clear();
            fireTableDataChanged(); // Lebih aman saat clear semua
        }
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.size();
    }

    @Override
    public String getColumnName(int column) {
        return column >= 0 && column < columnNames.size() ? columnNames.get(column) : null;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        if (rowIndex >= 0 && rowIndex < data.size() &&
            columnIndex >= 0 && columnIndex < columnNames.size()) {
            return data.get(rowIndex).get(columnIndex);
        }
        return null;
    }

    @Override
    public void setValueAt(Object value, int row, int col) {
        if (row >= 0 && row < data.size() && col >= 0 && col < columnNames.size()) {
            data.get(row).set(col, value);
            fireTableCellUpdated(row, col);
        }
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false; // Semua kolom tidak bisa diedit langsung
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        if (data.isEmpty()) return Object.class;
        Object val = getValueAt(0, columnIndex);
        return val != null ? val.getClass() : Object.class;
    }
}
