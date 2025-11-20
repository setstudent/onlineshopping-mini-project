package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class ButtonEditor extends DefaultCellEditor {
    private JButton button;
    private boolean isPushed;

    public ButtonEditor(String text, Color color, ActionListener action) {
        super(new JTextField());
        button = new JButton(text);
        button.setFocusPainted(false);
        button.setBorderPainted(true);

        button.addActionListener(e -> {
            fireEditingStopped(); 
            action.actionPerformed(e);
        });
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value,
                                                 boolean isSelected, int row, int column) {
        isPushed = true;
        return button;
    }

    @Override
    public Object getCellEditorValue() {
        isPushed = false;
        return null;
    }
}
