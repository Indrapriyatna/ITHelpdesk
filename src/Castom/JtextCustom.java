package Castom;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.metal.MetalTextFieldUI;

public class JtextCustom extends JTextField {

    private TextFieldUI textUI;

    public JtextCustom() {
        textUI = new TextFieldUI(this);
        setUI(textUI);
    }

    private class TextFieldUI extends MetalTextFieldUI {
        private JTextField textfield;
        private Border border;
        private int round = 15;
        private List<String> items = new ArrayList<>();

        public TextFieldUI(JTextField textfield) {
            this.textfield = textfield;
            border = new Border(10);
            border.setRound(round);
            textfield.setBorder(border);
            textfield.setOpaque(false);

            // Warna seleksi teks
            textfield.setSelectionColor(new Color(173, 216, 230)); // biru muda
            textfield.setSelectedTextColor(Color.BLACK);

            // 🔹 Warna border default abu-abu, fokus biru muda
            border.setColor(new Color(180, 180, 180)); // abu-abu default

            textfield.addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    border.setColor(new Color(100, 180, 255)); // biru muda saat fokus
                    textfield.repaint();
                }

                @Override
                public void focusLost(FocusEvent e) {
                    border.setColor(new Color(180, 180, 180)); // kembali abu-abu
                    textfield.repaint();
                }
            });
        }

        @Override
        protected void paintBackground(Graphics g) {
            if (textfield.isOpaque()) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(textfield.getBackground());
                g2.fillRoundRect(0, 0, textfield.getWidth(), textfield.getHeight(), round, round);
                g2.dispose();
            }
        }

        // 🔸 Inner class untuk border kustom
        private class Border extends EmptyBorder {

            private Color color = new Color(180, 180, 180); // abu-abu default
            private int round;

            public Border(int border) {
                super(border, border, border, border);
            }

            public void setColor(Color color) {
                this.color = color;
            }

            public void setRound(int round) {
                this.round = round;
            }

            @Override
            public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.drawRoundRect(x, y, width - 1, height - 1, round, round);
                g2.dispose();
            }
        }
    }
}
