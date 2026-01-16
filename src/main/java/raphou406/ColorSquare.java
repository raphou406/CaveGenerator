package raphou406;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.JPanel;

public class ColorSquare extends JPanel {

    public Color color;
    private Dimension cellSize;

    public ColorSquare(Color color) {
        this(color, new Dimension(15, 15));
    }
    public ColorSquare(Color color, Dimension dimension) {
        this.color = color;
        setOpaque(true);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(color);
        g.fillRect(0, 0, getWidth(), getHeight());
    }

    @Override
    public Dimension getPreferredSize() {
        return cellSize;
    }

}
