class Shared {
    private int data;
    private boolean hasData = false;

    public synchronized void produce(int value) {
        while (hasData) { // If data is already present, wait
            try { wait(); } catch (InterruptedException e) {}
        }
        data = value;
        System.out.println("Produced: " + data);
        hasData = true;
        notify(); // Notify consumer
    }

    public synchronized void consume() {
        while (!hasData) { // If no data, wait
            try { wait(); } catch (InterruptedException e) {}
        }
        System.out.println("Consumed: " + data);
        hasData = false;
        notify(); // Notify producer
    }
}

class Producer extends Thread {
    private Shared s;
    Producer(Shared s) { this.s = s; }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            s.produce(i);
        }
    }
}

class Consumer extends Thread {
    private Shared s;
    Consumer(Shared s) { this.s = s; }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            s.consume();
        }
    }
}
 class Testq1 {
    public static void main(String[] args) {
        Shared shared = new Shared();
        new Producer(shared).start();
        new Consumer(shared).start();
    }
}
