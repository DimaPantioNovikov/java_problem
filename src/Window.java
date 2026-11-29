import org.apache.poi.ss.usermodel.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Window {

    private static File file;
    private static DefaultTableModel model;
    private static final DataFormatter fmt = new DataFormatter();

    public static void main(String[] args) {
        // Захист від хибного спрацювання на нестандартно стиснених файлах.
        org.apache.poi.openxml4j.util.ZipSecureFile.setMinInflateRatio(0);
        SwingUtilities.invokeLater(() -> {
            JFileChooser chooser = new JFileChooser();
            // Відразу відкриваємо папку з файлом даних, якщо він є.
            File def = new File("src", "Library_Store_Data.xlsx");
            if (!def.exists()) def = new File("Library_Store_Data.xlsx");
            if (def.exists()) chooser.setSelectedFile(def.getAbsoluteFile());
            if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) return;
            file = chooser.getSelectedFile();

            try {
                model = loadExcel(file);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Помилка читання: " + e.getMessage());
                return;
            }

            JTable table = new JTable(model);
            table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
            table.setRowHeight(24);

            JButton addBtn = new JButton("Додати рядок");
            addBtn.addActionListener(e -> {
                model.addRow(new Object[model.getColumnCount()]);
                // заповнюємо порожніми рядками замість null
                int last = model.getRowCount() - 1;
                for (int c = 0; c < model.getColumnCount(); c++) model.setValueAt("", last, c);
            });

            JButton delBtn = new JButton("Видалити рядок");
            delBtn.addActionListener(e -> {
                if (table.isEditing()) table.getCellEditor().stopCellEditing();
                int[] sel = table.getSelectedRows();
                for (int i = sel.length - 1; i >= 0; i--) model.removeRow(sel[i]);
            });

            JButton saveBtn = new JButton("Зберегти");
            saveBtn.addActionListener(e -> {
                if (table.isEditing()) table.getCellEditor().stopCellEditing(); // фіксуємо незавершене редагування
                try {
                    saveExcel();
                    JOptionPane.showMessageDialog(null, "Збережено!");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Помилка збереження: " + ex.getMessage()
                            + "\n(Перевірте, чи файл не відкритий в Excel)");
                }
            });

            JPanel buttons = new JPanel();
            buttons.add(addBtn);
            buttons.add(delBtn);
            buttons.add(saveBtn);

            JFrame frame = new JFrame("Excel: " + file.getName());
            frame.add(new JScrollPane(table), BorderLayout.CENTER);
            frame.add(buttons, BorderLayout.SOUTH);
            frame.setSize(900, 550);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }

    // ---------- Читання ----------
    static DefaultTableModel loadExcel(File f) throws Exception {
        try (InputStream in = new FileInputStream(f);
             Workbook wb = WorkbookFactory.create(in)) {
            Sheet sheet = wb.getSheetAt(0);

            List<Object[]> rows = new ArrayList<>();
            int maxCols = 0;
            for (Row row : sheet) {
                int last = Math.max(row.getLastCellNum(), 0);
                maxCols = Math.max(maxCols, last);
                Object[] data = new Object[last];
                for (int c = 0; c < last; c++) {
                    Cell cell = row.getCell(c);
                    data[c] = cell == null ? "" : fmt.formatCellValue(cell);
                }
                rows.add(data);
            }
            if (rows.isEmpty()) return new DefaultTableModel();

            Object[] header = new Object[maxCols];
            Object[] first = rows.get(0);
            for (int i = 0; i < maxCols; i++) header[i] = i < first.length ? first[i] : "";

            DefaultTableModel m = new DefaultTableModel(header, 0);
            for (int r = 1; r < rows.size(); r++) {
                Object[] src = rows.get(r);
                Object[] padded = new Object[maxCols];
                for (int i = 0; i < maxCols; i++) padded[i] = i < src.length ? src[i] : "";
                m.addRow(padded);
            }
            return m;
        }
    }

    // ---------- Збереження ----------
    static void saveExcel() throws Exception {
        Workbook wb;
        try (InputStream in = new FileInputStream(file)) {
            wb = WorkbookFactory.create(in);   // читаємо повністю в пам'ять, потім потік закривається
        }

        try (Workbook workbook = wb) {
            Sheet sheet = workbook.getSheetAt(0);

            // рядок 0 в Excel = заголовки, дані починаються з рядка 1
            for (int r = 0; r < model.getRowCount(); r++) {
                Row row = sheet.getRow(r + 1);
                if (row == null) row = sheet.createRow(r + 1);

                for (int c = 0; c < model.getColumnCount(); c++) {
                    Object v = model.getValueAt(r, c);
                    String text = v == null ? "" : v.toString();

                    Cell cell = row.getCell(c);
                    if (cell == null) cell = row.createCell(c);

                    // формулу, яку не чіпали, залишаємо як є
                    if (cell.getCellType() == CellType.FORMULA
                            && fmt.formatCellValue(cell).equals(text)) continue;

                    writeValue(cell, text);
                }
            }

            // прибираємо зайві рядки (якщо видаляли в таблиці)
            for (int r = sheet.getLastRowNum(); r > model.getRowCount(); r--) {
                Row extra = sheet.getRow(r);
                if (extra != null) sheet.removeRow(extra);
            }

            try (OutputStream out = new FileOutputStream(file)) {
                workbook.write(out);
            }
        }
    }

    static void writeValue(Cell cell, String text) {
        if (text.isEmpty()) {
            cell.setBlank();
        } else if (text.matches("-?[1-9]\\d*([.,]\\d+)?|-?0([.,]\\d+)?")) {
            // схоже на число (але "0501234567" залишиться текстом)
            cell.setCellValue(Double.parseDouble(text.replace(',', '.')));
        } else {
            cell.setCellValue(text);
        }
    }
}