package task;

import java.net.InetSocketAddress;
import java.net.Socket;


interface Task {
    void start();
    void stop();
}

public class Task5 implements Task {
    private String host;
    private int from, to;
    private boolean scanning = false;
    private Thread worker;

    public static void solve() throws InterruptedException {
        var scanner = new Task5("localhost", 1000, 10000);
        scanner.startScan();
        Thread.sleep(2000);
        scanner.stopScan();
        System.out.println("Scan stopped");
    }

    public Task5(String h, int f, int t) {
        host = h;
        from = f;
        to = t;
    }

    @Override
    public void start() { 
        startScan(); 
    }
    
    @Override
    public void stop() { 
        stopScan(); 
    }
    
    private void startScan() {
        if (scanning) return;
        scanning = true;
        worker = new Thread(() -> {
            System.out.println("Scanning " + host);
            for (int p = from; p <= to && scanning; p++) {
                if (checkPort(p)) 
                    System.out.println("Port " + p + " is open");
            }
            System.out.println("Done");
            scanning = false;
        });
        worker.start();
    }
    
    private void stopScan() {
        scanning = false;
        if (worker != null) worker.interrupt();
    }
    
    private boolean checkPort(int port) {
        try (Socket s = new Socket()) {
            s.connect(new InetSocketAddress(host, port), 200);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}