public class TrafficThread extends Thread {
    private LaneSignal signal;

    public TrafficThread(LaneSignal signal, String name) {
        super(name);
        this.signal = signal;
    }

    @Override
    public void run() {
        while (true) {
            signal.changeToGreen();
            signal.changeToRed();
        }
    }
}