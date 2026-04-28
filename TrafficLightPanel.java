import javax.swing.*;
import java.awt.*;

public class TrafficLightPanel extends JPanel {

    private String currentColor = "RED";

    public void setColor(String color) {
        this.currentColor = color;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Background box
        g.setColor(Color.BLACK);
        g.fillRoundRect(50, 20, 100, 260, 30, 30);

        // RED light
        g.setColor(currentColor.equals("RED") ? Color.RED : Color.DARK_GRAY);
        g.fillOval(75, 40, 50, 50);

        // YELLOW light
        g.setColor(currentColor.equals("YELLOW") ? Color.YELLOW : Color.DARK_GRAY);
        g.fillOval(75, 110, 50, 50);

        // GREEN light
        g.setColor(currentColor.equals("GREEN") ? Color.GREEN : Color.DARK_GRAY);
        g.fillOval(75, 180, 50, 50);
    }
}