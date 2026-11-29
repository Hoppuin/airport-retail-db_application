package View;

import java.awt.Component;
import java.awt.Cursor;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashSet;
import java.util.Set;
import java.util.function.IntConsumer;
import javax.swing.ImageIcon;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class EditButtonColumn {

    private EditButtonColumn() {}

    @SuppressWarnings("unchecked")
    public static void install(JTable table, int col, String iconPath, IntConsumer onClick) {
        Image img = new ImageIcon(EditButtonColumn.class.getResource(iconPath))
                .getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        ImageIcon icon = new ImageIcon(img);

        // 1. Renderer: draw the icon in this column
        table.getColumnModel().getColumn(col).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean sel, boolean focus, int row, int column) {
                super.getTableCellRendererComponent(t, null, sel, focus, row, column);
                setIcon(icon);
                setHorizontalAlignment(CENTER);
                return this;
            }
        });

        // 2. Click listener: run onClick if the click was in this column
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                int column = table.columnAtPoint(e.getPoint());
                if (row >= 0 && column == col) {
                    onClick.accept(table.convertRowIndexToModel(row));
                }
            }
        });

        // 3. Cursor listener: one shared listener for all button columns of this table
        Set<Integer> buttonCols = (Set<Integer>) table.getClientProperty("buttonCols");
        if (buttonCols == null) {
            buttonCols = new HashSet<>();
            table.putClientProperty("buttonCols", buttonCols);
            final Set<Integer> cols = buttonCols;

            table.addMouseMotionListener(new MouseAdapter() {
                @Override
                public void mouseMoved(MouseEvent e) {
                    int row = table.rowAtPoint(e.getPoint());
                    int column = table.columnAtPoint(e.getPoint());
                    table.setCursor(row >= 0 && cols.contains(column)
                            ? Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
                            : Cursor.getDefaultCursor());
                }
            });
        }
        buttonCols.add(col);
    }
}