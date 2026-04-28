import javax.swing.*;
import java.awt.*;

public class TrafficGUI {

    JLabel lane1 = new JLabel("RED", SwingConstants.CENTER);
    JLabel lane2 = new JLabel("RED", SwingConstants.CENTER);

    public TrafficGUI() {
        JFrame frame = new JFrame("Traffic System");
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(2,1));

        lane1.setOpaque(true);
        lane2.setOpaque(true);

        frame.add(lane1);
        frame.add(lane2);

        frame.setVisible(true);

        LaneSignal signal = new LaneSignal();

        new Thread(() -> {
            while (true) {
                synchronized (signal) {
                    lane1.setText("GREEN");
                    lane1.setBackground(Color.GREEN);
                    lane2.setText("RED");
                    lane2.setBackground(Color.RED);
                    sleep();
                }

                synchronized (signal) {
                    lane1.setText("RED");
                    lane1.setBackground(Color.RED);
                    lane2.setText("GREEN");
                    lane2.setBackground(Color.GREEN);
                    sleep();
                }
            }
        }).start();
    }

    private void sleep() {
        try {
            Thread.sleep(2000);
        } catch (Exception e) {}
    }
}