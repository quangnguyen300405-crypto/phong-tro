package phongtro;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;

final class GiaoDien {
    static final Color NEN = new Color(22, 43, 65);
    static final Color XANH = new Color(0, 114, 106);
    static final Color MUC = new Color(38, 55, 75);
    static final Color MO = new Color(87, 107, 127);
    static final Color NHAT = new Color(239, 245, 248);
    static final Color VIEN = new Color(196, 210, 219);

    static Font chu(int size, int style) {
        return new Font("Segoe UI", style, size);
    }
    static void khoiTao() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) { }
        UIManager.put("Button.select", new Color(100, 169, 165));
        UIManager.put("ComboBox.selectionBackground", XANH);
        UIManager.put("ComboBox.selectionForeground", Color.WHITE);
        UIManager.put("ComboBox.buttonBackground", NHAT);
        UIManager.put("TableHeader.cellBorder", BorderFactory.createEmptyBorder(0,5,0,5));
    }
    static void mau(Container root) {
        root.setBackground(Color.WHITE);
        for (Component c : root.getComponents()) {
            c.setFont(chu(14, Font.PLAIN));
            c.setForeground(MUC);
            if (c instanceof JLabel) c.setFont(chu(14,Font.BOLD));
            if (c instanceof JButton b) {
                b.setOpaque(true);
                b.setBackground(NHAT);
                b.setFocusPainted(false);
                b.setBorder(BorderFactory.createEmptyBorder(0,5,0,5));
                b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                b.setFont(chu(14,Font.BOLD));
                if (b.getText().equals("Xóa")) b.setForeground(new Color(170,45,50));
            }
            if (c instanceof JTextField t) {
                t.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(VIEN),
                    BorderFactory.createEmptyBorder(0,9,0,9)));
                t.setBackground(t.isEditable() ? Color.WHITE : NHAT);
            }
            if (c instanceof JComboBox<?> combo) {
                combo.setBackground(Color.WHITE);
                combo.setBorder(BorderFactory.createLineBorder(VIEN));
            }
            if (c instanceof JScrollPane scroll) {
                scroll.setBorder(BorderFactory.createLineBorder(VIEN));
                scroll.getViewport().setBackground(Color.WHITE);
            }
        }
    }
    static void chinh(JButton b) {
        b.setBackground(XANH);
        b.setForeground(Color.WHITE);
    }
    static void trang(JPanel p, JLabel title, JLabel sub, JLabel list, JLabel tag, JButton action) {
        mau(p);
        title.setFont(chu(27,Font.BOLD));
        sub.setFont(chu(17,Font.BOLD));
        list.setFont(chu(17,Font.BOLD));
        tag.setOpaque(true);
        tag.setHorizontalAlignment(SwingConstants.CENTER);
        tag.setFont(chu(12,Font.BOLD));
        tag.setForeground(XANH);
        tag.setBackground(new Color(225,245,239));
        chinh(action);
    }
    static void menu(Container root, JLabel brand, JLabel group, JLabel mode) {
        mau(root);
        root.setBackground(NEN);
        for (Component c : root.getComponents()) {
            c.setForeground(Color.WHITE);
            if (c instanceof JButton b) {
                b.setBackground(NEN);
                b.setHorizontalAlignment(SwingConstants.LEFT);
                b.setBorder(BorderFactory.createEmptyBorder(0,12,0,0));
            }
        }
        brand.setFont(chu(26,Font.BOLD));
        group.setForeground(new Color(112,219,198));
        mode.setFont(chu(13,Font.PLAIN));
        mode.setForeground(new Color(183,208,225));
        for (JLabel l : new JLabel[]{brand,group,mode})
            l.setBorder(BorderFactory.createEmptyBorder(0,12,0,0));
    }
    static void dangNhap(Container root, JLabel title, JLabel group, JLabel note, JButton login) {
        mau(root);
        chinh(login);
        title.setFont(chu(28,Font.BOLD));
        group.setForeground(XANH);
        note.setFont(chu(13,Font.PLAIN));
        note.setForeground(MO);
    }
    static void bang(JTable table, String[][] data) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        for (String[] row : data) model.addRow(row);
        table.setDefaultEditor(Object.class, null);
        table.setFont(chu(14,Font.PLAIN));
        table.setForeground(MUC);
        table.setRowHeight(36);
        table.setShowGrid(false);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(new Color(210,240,235));
        table.setSelectionForeground(MUC);
        JTableHeader h = table.getTableHeader();
        h.setReorderingAllowed(false);
        h.setPreferredSize(new Dimension(1,35));
        h.setFont(chu(13,Font.BOLD));
        h.setBackground(NHAT);
        h.setForeground(MUC);
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t,Object v,boolean selected,
                    boolean focus,int row,int col) {
                super.getTableCellRendererComponent(t,v,selected,focus,row,col);
                setHorizontalAlignment(CENTER);
                if (!selected) {
                    setBackground(row%2==0 ? Color.WHITE : new Color(247,250,252));
                    setForeground(switch(String.valueOf(v)) {
                        case "Trống", "Đã thanh toán" -> XANH;
                        case "Chưa thanh toán" -> new Color(167,87,0);
                        default -> MUC;
                    });
                }
                return this;
            }
        });
        for (int i=0;i<table.getColumnCount();i++) {
            int w=table.getColumnName(i).length()*8+24;
            for (String[] row : data)
                w=Math.max(w,table.getFontMetrics(table.getFont()).stringWidth(row[i])+18);
            table.getColumnModel().getColumn(i).setPreferredWidth(w);
        }
    }
    static void chuaLam(Component parent, String ten) {
        JOptionPane.showMessageDialog(parent, "Chức năng “"+ten+"” chưa được lập trình.",
            "Bản giao diện", JOptionPane.INFORMATION_MESSAGE);
    }
}
