import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Traffic Light System 🚦");
        frame.setSize(200, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        TrafficLightPanel panel = new TrafficLightPanel();
        frame.add(panel);

        frame.setVisible(true);

        TrafficController controller = new TrafficController(panel);

        Thread t = new Thread(controller);
        t.start();
    }
}