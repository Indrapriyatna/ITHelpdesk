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
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicTextAreaUI;

public class JTextAreaCustom extends JTextArea {

    private TextAreaUI textUI;

    public JTextAreaCustom() {
        textUI = new TextAreaUI(this);
        setUI(textUI);
        setLineWrap(true);
        setWrapStyleWord(true);
    }

    private class TextAreaUI extends BasicTextAreaUI {

        private JTextArea textarea;
        private Border border;
        private int round = 15;
        private List<String> items = new ArrayList<>();

        public int getRound() {
            return round;
        }

        public void setRound(int round) {
            this.round = round;
            border.setRound(round);
            textarea.repaint();
        }

        public List<String> getItems() {
            return items;
        }

        public void setItems(List<String> items) {
            this.items = items;
        }

        public TextAreaUI(JTextArea textarea) {
            this.textarea = textarea;
            border = new Border(10);
            border.setRound(round);
            textarea.setBorder(border);
            textarea.setOpaque(false);

            textarea.setSelectionColor(Color.RED);
            textarea.setSelectedTextColor(Color.YELLOW);

            textarea.addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    border.setColor(Color.CYAN);
                    textarea.repaint();
                }

                @Override
                public void focusLost(FocusEvent e) {
                    border.setColor(Color.PINK);
                    textarea.repaint();
                }
            });
        }

        @Override
        protected void paintBackground(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(textarea.getBackground());

            // Untuk textarea pakai fill, bukan draw
            g2.fillRoundRect(0, 0, textarea.getWidth(), textarea.getHeight(), round, round);

            g2.dispose();
        }

        private class Border extends EmptyBorder {

            private Color focusColor = Color.BLUE;
            private Color color = Color.GREEN;
            private int round;

            public Color getFocusColor() {
                return focusColor;
            }

            public void setFocusColor(Color focusColor) {
                this.focusColor = focusColor;
            }

            public Color getColor() {
                return color;
            }

            public void setColor(Color color) {
                this.color = color;
            }

            public int getRound() {
                return round;
            }

            public void setRound(int round) {
                this.round = round;
            }

            public Border(int border) {
                super(border, border, border, border);
            }

            public Border() {
                this(5);
            }

            @Override
            public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (c.isFocusOwner()) {
                    g2.setColor(focusColor);
                } else {
                    g2.setColor(color);
                }

                g2.drawRoundRect(x, y, width - 1, height - 1, round, round);

                g2.dispose();
            }
        }
    }
}
