public class LaneSignal extends TrafficSignal implements SignalControl {
    private static final Object lock = new Object();
    @Override
    public void changeToGreen() {
        synchronized (lock) {
            color = "GREEN";
            System.out.println(Thread.currentThread().getName() + " is GREEN");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {}
        }
    }
    @Override
    public void changeToRed() {
        color = "RED";
        System.out.println(Thread.currentThread().getName() + " is RED");
    }

    @Override
    public void displaySignal() {
        System.out.println("Current Color: " + color);
    }
}