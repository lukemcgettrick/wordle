import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class Box extends JLabel {
    private char letter;
    private Color color;
    private JLabel label;

    public Box() {
        letter = ' ';
        color = Color.LIGHT_GRAY;
        label = new JLabel(" ", SwingConstants.CENTER);
        label.setOpaque(true);
        label.setBackground(color);
        label.setFont(new Font("Arial", Font.BOLD, 24));
        label.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
        setLayout(new java.awt.BorderLayout());
        add(label, java.awt.BorderLayout.CENTER);

    }

    public void setLetter(char c) {
        letter = c;
        label.setText(String.valueOf(c));
    }

    public void setColor(Color c) {
        color = c;
        label.setBackground(color);
    }

    public JLabel getLabel() {
        return label;
    }

}