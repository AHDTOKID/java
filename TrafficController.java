public class TrafficController extends TrafficSignal implements SignalControl, Runnable {

    private TrafficLightPanel panel;

    public TrafficController(TrafficLightPanel panel) {
        this.panel = panel;
    }

    @Override
    public synchronized void setRed() {
        currentState = "RED";
        panel.setColor("RED");
        displayState();
    }

    @Override
    public synchronized void setYellow() {
        currentState = "YELLOW";
        panel.setColor("YELLOW");
        displayState();
    }

    @Override
    public synchronized void setGreen() {
        currentState = "GREEN";
        panel.setColor("GREEN");
        displayState();
    }

    @Override
    public void displayState() {
        System.out.println("Signal: " + currentState);
    }

    @Override
    public void run() {
        while (true) {
            try {
                setRed();
                Thread.sleep(3000);

                setYellow();
                Thread.sleep(1000);

                setGreen();
                Thread.sleep(3000);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}